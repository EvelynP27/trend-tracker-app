package com.evelyn.trendtracker.ingestion;

import com.evelyn.trendtracker.model.Article;
import java.util.List;

/**
 * Defines an interface for sources that provide trend-related articles.
 *
 * Implementations may retrieve articles from external platforms such
 * as RSS feeds, APIs, or other data providers.
 */
public interface TrendSource {

    List<Article> fetch();

}