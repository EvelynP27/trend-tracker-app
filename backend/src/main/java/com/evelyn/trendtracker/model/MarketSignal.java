package com.evelyn.trendtracker.model;

import java.util.List;

/**
 * Represents an interpreted signal generated from trend behavior.
 *
 * Combines trend velocity, sentiment changes, and anomaly detection
 * results to produce recommendations such as BUY, SELL, or WATCH.
 */
public class MarketSignal {

    private String keyword;
    private String recommendation;
    private double confidence;

    private double mentionVelocity;
    private double mentionGrowth;
    private double sentimentDelta;

    private List<String> reasons;
    private boolean anomalyDetected;
    private double anomalyScore;

    public MarketSignal(
            String keyword,
            String recommendation,
            double confidence,
            double mentionVelocity,
            double mentionGrowth,
            double sentimentDelta,
            boolean anomalyDetected,
            double anomalyScore,
            List<String> reasons
    ) {
        this.keyword = keyword;
        this.recommendation = recommendation;
        this.confidence = confidence;
        this.mentionVelocity = mentionVelocity;
        this.mentionGrowth = mentionGrowth;
        this.sentimentDelta = sentimentDelta;
        this.anomalyDetected = anomalyDetected;
        this.anomalyScore = anomalyScore;
        this.reasons = reasons;
    }

    public String getKeyword() {
        return keyword;
    }

    public String getRecommendation() {
        return recommendation;
    }

    public double getConfidence() {
        return confidence;
    }

    public double getMentionVelocity() {
        return mentionVelocity;
    }

    public double getMentionGrowth() {
        return mentionGrowth;
    }

    public double getSentimentDelta() {
        return sentimentDelta;
    }

    public List<String> getReasons() {
        return reasons;
    }

    public boolean isAnomalyDetected() {return anomalyDetected;}

    public double getAnomalyScore() {return anomalyScore;}
}