package com.evelyn.trendtracker.scraper;

import com.evelyn.trendtracker.ingestion.TrendSource;
import com.evelyn.trendtracker.model.Article;
import com.rometools.rome.feed.synd.SyndEntry;
import com.rometools.rome.feed.synd.SyndFeed;
import com.rometools.rome.io.SyndFeedInput;
import com.rometools.rome.io.XmlReader;
import org.springframework.stereotype.Component;
import java.net.URL;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Provides news articles from RSS feeds.
 *
 * Implements the trend source interface and converts RSS entries
 * into Article objects for downstream processing.
 */
@Component
public class RssNewsSource implements TrendSource {

    private static final String RSS_URL =
            "https://techcrunch.com/category/artificial-intelligence/feed/";

    private final ArticleScraper articleScraper;

    public RssNewsSource(ArticleScraper articleScraper) {
        this.articleScraper = articleScraper;
    }

    @Override
    public List<Article> fetch() {

        List<Article> articles = new ArrayList<>();

        try {

            SyndFeed feed =
                    new SyndFeedInput()
                            .build(
                                    new XmlReader(
                                            new URL(RSS_URL)
                                    )
                            );

            for (SyndEntry entry : feed.getEntries()) {

                Article article = new Article();

                article.setSource("TechCrunch");
                article.setTitle(entry.getTitle());
                article.setUrl(entry.getLink());

                article.setText(
                        articleScraper.scrape(
                                entry.getLink()
                        )
                );

                article.setPublishedAt(
                        entry.getPublishedDate() == null
                                ? Instant.now()
                                : entry.getPublishedDate().toInstant()
                );

                articles.add(article);
            }

        } catch (Exception e) {

            e.printStackTrace();

        }

        return articles;
    }
}