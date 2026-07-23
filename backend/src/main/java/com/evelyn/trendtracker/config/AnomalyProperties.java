package com.evelyn.trendtracker.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Stores configuration parameters for trend anomaly detection.
 *
 * Controls thresholds and tuning values used when identifying
 * unusual changes in trend behavior.
 */
@ConfigurationProperties(prefix = "anomaly")
public class AnomalyProperties {

    private double mentionMultiplier = 2.0;

    public double getMentionMultiplier() {
        return mentionMultiplier;
    }

    public void setMentionMultiplier(double mentionMultiplier) {
        this.mentionMultiplier = mentionMultiplier;
    }
}