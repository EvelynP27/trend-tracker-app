package com.evelyn.trendtracker.repository;

import com.evelyn.trendtracker.model.Article;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Provides database operations for stored articles.
 *
 * Extends Spring Data JPA functionality for querying
 * and managing collected article records.
 */
public interface ArticleRepository
        extends JpaRepository<Article, Long> {

    boolean existsByUrl(String url);

}