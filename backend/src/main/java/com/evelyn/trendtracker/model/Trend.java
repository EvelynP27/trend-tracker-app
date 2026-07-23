package com.evelyn.trendtracker.model;

import jakarta.persistence.*;

/**
 * Represents a tracked trending topic.
 *
 * A trend is identified by its keyword and is associated with
 * historical snapshots that capture changes in popularity and sentiment.
 */
@Entity
public class Trend {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String keyword;

    public Trend() {
    }

    public Trend(String keyword) {
        this.keyword = keyword;
    }

    public Long getId() {
        return id;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }
}