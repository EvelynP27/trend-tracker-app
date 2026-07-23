package com.evelyn.trendtracker.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Stores configuration properties for Hugging Face integration.
 *
 * Provides access to external machine learning service settings
 * used by the sentiment analysis component.
 */
@ConfigurationProperties(prefix = "huggingface")
public class HuggingFaceProperties {

    private String apiKey;

    private String model = "ProsusAI/finbert";

    public String getApiKey() {
        return apiKey;
    }

    public void setApiKey(String apiKey) {
        this.apiKey = apiKey;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }
}