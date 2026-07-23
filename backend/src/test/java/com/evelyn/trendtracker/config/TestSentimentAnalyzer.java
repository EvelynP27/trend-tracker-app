package com.evelyn.trendtracker.config;

import com.evelyn.trendtracker.analysis.SentimentAnalyzer;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Test implementation of sentiment analysis.
 *
 * Provides deterministic sentiment scores during automated tests
 * without requiring external machine learning services.
 */
@Component
@Profile("test")
public class TestSentimentAnalyzer implements SentimentAnalyzer {

    @Override
    public double analyze(String text) {
        return 0.5;
    }
}