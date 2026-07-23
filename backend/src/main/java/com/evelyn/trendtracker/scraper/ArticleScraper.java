package com.evelyn.trendtracker.scraper;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.springframework.stereotype.Component;

/**
 * Retrieves and processes article content from external sources.
 *
 * Converts external article data into application-level objects
 * used by the ingestion and analysis pipeline.
 */
@Component
public class ArticleScraper {

    public String scrape(String url) {

        try {

            Document document =
                    Jsoup.connect(url)
                            .userAgent(
                                    "Mozilla/5.0"
                            )
                            .timeout(10000)
                            .get();

            Element article =
                    document.selectFirst(
                            "article"
                    );

            if (article != null) {

                String text = article.text();

                if (text.length() < 200) {
                    return "";
                }

                return text;
            }

            Element content =
                    document.selectFirst(
                            "div.entry-content"
                    );

            if (content != null) {

                String text = content.text();

                if (text.length() < 200) {
                    return "";
                }

                return text;
            }

            return "";

        } catch (Exception e) {

            System.out.println(
                    "Failed to scrape: " + url
            );

            return "";

        }
    }
}