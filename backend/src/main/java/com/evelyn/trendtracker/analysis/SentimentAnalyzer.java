package com.evelyn.trendtracker.analysis;

/**
 * Defines the interface for article sentiment analysis.
 *
 * Implementations analyze text and return a sentiment score
 * representing the overall tone of the content.
 */
public interface SentimentAnalyzer {

    double analyze(String text);

}