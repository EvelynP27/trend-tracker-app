package com.evelyn.trendtracker.model;

import jakarta.persistence.*;
import java.time.Instant;

/**
 * Stores a single measurement of a trend at a specific point in time.
 *
 * Each snapshot contains aggregated mention volume and sentiment
 * information generated from newly processed articles.
 */
@Entity
public class TrendSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "trend_id")
    private Trend trend;
    private Instant timestamp;
    private String source;
    private int mentionCount;
    private double sentimentScore;

    public TrendSnapshot() {
    }

    public Long getId() {
        return id;
    }

    public Trend getTrend() {
        return trend;
    }

    public void setTrend(Trend trend) {
        this.trend = trend;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getMentionCount() {
        return mentionCount;
    }

    public void setMentionCount(int mentionCount) {
        this.mentionCount = mentionCount;
    }

    public double getSentimentScore() {
        return sentimentScore;
    }

    public void setSentimentScore(double sentimentScore) {
        this.sentimentScore = sentimentScore;
    }
}