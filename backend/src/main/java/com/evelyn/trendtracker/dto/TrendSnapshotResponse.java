package com.evelyn.trendtracker.dto;

import java.time.Instant;

/**
 * Data transfer object representing trend snapshot data returned by the API.
 *
 * Separates externally exposed response data from internal persistence
 * entities.
 */
public class TrendSnapshotResponse {

    private Instant timestamp;
    private String source;
    private int mentionCount;
    private double sentimentScore;

    public TrendSnapshotResponse(
            Instant timestamp,
            String source,
            int mentionCount,
            double sentimentScore
    ) {
        this.timestamp = timestamp;
        this.source = source;
        this.mentionCount = mentionCount;
        this.sentimentScore = sentimentScore;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public String getSource() {
        return source;
    }

    public int getMentionCount() {
        return mentionCount;
    }

    public double getSentimentScore() {
        return sentimentScore;
    }
}