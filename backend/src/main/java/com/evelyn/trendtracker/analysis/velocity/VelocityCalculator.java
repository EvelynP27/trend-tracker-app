package com.evelyn.trendtracker.analysis.velocity;

import com.evelyn.trendtracker.model.TrendSnapshot;
import org.springframework.stereotype.Component;
import java.time.Duration;

/**
 * Calculates trend velocity metrics.
 *
 * Measures changes in trend activity over time to help identify
 * accelerating or declining topics.
 */
@Component
public class VelocityCalculator {

    public VelocityResult calculate(
            TrendSnapshot previous,
            TrendSnapshot current
    ) {

        double minutes = Duration
                .between(
                        previous.getTimestamp(),
                        current.getTimestamp()
                )
                .toMillis() / 60000.0;

        if (minutes <= 0) {
            minutes = 1;
        }

        double mentionDifference =
                current.getMentionCount()
                        - previous.getMentionCount();

        double mentionsPerMinute =
                mentionDifference / minutes;

        double mentionGrowth = 0.0;

        if (previous.getMentionCount() > 0) {

            mentionGrowth =
                    (double) mentionDifference
                            / previous.getMentionCount();
        }

        double sentimentDelta =
                current.getSentimentScore()
                        - previous.getSentimentScore();

        return new VelocityResult(
                mentionsPerMinute,
                mentionGrowth,
                sentimentDelta
        );
    }
}