package com.evelyn.trendtracker.analysis.anomaly;

/**
 * Represents the result of anomaly analysis for a trend.
 *
 * Contains information describing whether an unusual pattern was
 * detected and the corresponding anomaly score.
 */
public record AnomalyResult(
        boolean anomalous,
        double score,
        String explanation
) {}