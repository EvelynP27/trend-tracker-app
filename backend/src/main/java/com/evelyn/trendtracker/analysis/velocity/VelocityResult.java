package com.evelyn.trendtracker.analysis.velocity;

/**
 * Represents calculated trend velocity information.
 *
 * Stores metrics describing the rate of change in trend activity.
 */
public record VelocityResult(
        double mentionsPerMinute,
        double mentionGrowth,
        double sentimentDelta
) {}