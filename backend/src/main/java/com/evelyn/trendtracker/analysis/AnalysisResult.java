package com.evelyn.trendtracker.analysis;

/**
 * Represents the intermediate output of article analysis.
 *
 * Contains an extracted keyword and associated sentiment information
 * used during trend aggregation.
 */
public record AnalysisResult(
        String keyword,
        double sentimentScore
) {}