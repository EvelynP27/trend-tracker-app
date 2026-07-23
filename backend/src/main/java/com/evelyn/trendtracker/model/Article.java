package com.evelyn.trendtracker.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Represents a collected news article from an external source.
 *
 * Articles are stored as the raw input data for keyword extraction,
 * sentiment analysis, and trend aggregation.
 */
@Entity
public class Article {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String url;

    private String source;

    private String title;

    @Column(columnDefinition = "TEXT")
    private String text;

    private Instant publishedAt;

    private Instant scrapedAt;

    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getSource() {
        return source;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    public Instant getPublishedAt() {
        return publishedAt;
    }

    public Instant getScrapedAt() {
        return scrapedAt;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setText(String text) {
        this.text = text;
    }

    public void setPublishedAt(Instant publishedAt) {
        this.publishedAt = publishedAt;
    }

    public void setScrapedAt(Instant scrapedAt) {
        this.scrapedAt = scrapedAt;
    }
}