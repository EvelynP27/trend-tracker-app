package com.evelyn.trendtracker.analysis;

import com.evelyn.trendtracker.config.HuggingFaceProperties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.List;
import java.util.Map;

/**
 * Provides sentiment analysis using a Hugging Face inference model.
 *
 * Sends article text to a hosted machine learning model and converts
 * the response into a normalized sentiment score.
 */
@Component
@Profile("huggingface")
public class HuggingFaceSentimentAnalyzer
        implements SentimentAnalyzer {

    private final HuggingFaceProperties properties;
    private final WebClient webClient;

    private static final Logger logger =
            LoggerFactory.getLogger(
                    HuggingFaceSentimentAnalyzer.class
            );

    public HuggingFaceSentimentAnalyzer(
            HuggingFaceProperties properties
    ) {

        this.properties = properties;

        this.webClient =
                WebClient.builder()
                        .baseUrl(
                                "https://router.huggingface.co"
                        )
                        .build();
    }

    @Override
    public double analyze(String text) {
        
        try {

            List<List<Map<String, Object>>> response =
                    webClient.post()
                            .uri(
                                    "/hf-inference/models/"
                                            + properties.getModel()
                            )
                            .header(
                                    "Authorization",
                                    "Bearer "
                                            + properties.getApiKey()
                            )
                            .bodyValue(
                                    Map.of(
                                            "inputs",
                                            text.substring(
                                                    0,
                                                    Math.min(text.length(), 512)
                                            )
                                    )
                            )
                            .retrieve()
                            .onStatus(
                                    status -> status.isError(),
                                    clientResponse ->
                                            clientResponse.bodyToMono(String.class)
                                                    .map(body ->
                                                            new RuntimeException(
                                                                    "HF error: " + body
                                                            )
                                                    )
                            )
                            .bodyToMono(List.class)
                            .block();

            if (response == null ||
                    response.isEmpty()) {

                return 0.5;
            }

            List<Map<String, Object>> results =
                    response.get(0);

            double score = 0.5;

            for (Map<String, Object> result : results) {

                String label =
                        result.get("label")
                                .toString()
                                .toLowerCase()
                                .trim();

                double confidence =
                        Double.parseDouble(
                                result.get("score")
                                        .toString()
                        );

                if (label.contains("positive")) {

                    score += confidence / 2;

                } else if (label.contains("negative")) {

                    score -= confidence / 2;
                }
            }

            return Math.min(
                    Math.max(score, 0),
                    1
            );

        } catch (Exception e) {

            logger.error(
                    "FinBERT sentiment analysis failed",
                    e
            );

            return 0.5;
        }
    }
}