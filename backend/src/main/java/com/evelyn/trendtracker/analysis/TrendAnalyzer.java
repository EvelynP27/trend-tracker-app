package com.evelyn.trendtracker.analysis;

import org.springframework.stereotype.Service;
import com.evelyn.trendtracker.model.Article;
import java.util.List;
import java.util.ArrayList;

/**
 * Analyzes articles to produce intermediate trend signals.
 *
 * Extracts candidate keywords, calculates sentiment scores,
 * and produces analysis results used during trend aggregation.
 */
@Service
public class TrendAnalyzer {

    private final SentimentAnalyzer sentimentAnalyzer;
    private final KeywordExtractor keywordExtractor;

    public TrendAnalyzer(
            SentimentAnalyzer sentimentAnalyzer,
            KeywordExtractor keywordExtractor
    ) {
        this.sentimentAnalyzer = sentimentAnalyzer;
        this.keywordExtractor = keywordExtractor;
    }

    public List<AnalysisResult> analyze(
            Article article
    ) {

        List<String> keywords =
                keywordExtractor.extract(
                        article.getTitle(),
                        article.getText()
                );

        double sentiment =
                sentimentAnalyzer.analyze(
                        article.getText()
                );

        List<AnalysisResult> results =
                new ArrayList<>();

        for (String keyword : keywords) {

            results.add(
                    new AnalysisResult(
                            keyword,
                            sentiment
                    )
            );
        }

        return results;
    }
}