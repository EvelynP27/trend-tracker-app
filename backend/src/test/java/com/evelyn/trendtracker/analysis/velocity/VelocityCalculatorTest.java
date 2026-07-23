package com.evelyn.trendtracker.analysis.velocity;

import com.evelyn.trendtracker.model.TrendSnapshot;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests trend velocity calculations.
 *
 * Verifies that changes in mention counts are correctly converted
 * into growth metrics used for trend acceleration analysis.
 */
class VelocityCalculatorTest {

    private final VelocityCalculator calculator =
            new VelocityCalculator();

    @Test
    void calculatesMentionGrowthCorrectly() {

        TrendSnapshot previous = new TrendSnapshot();
        previous.setMentionCount(100);
        previous.setSentimentScore(0.5);
        previous.setTimestamp(
                Instant.parse("2026-07-22T10:00:00Z")
        );

        TrendSnapshot current = new TrendSnapshot();
        current.setMentionCount(150);
        current.setSentimentScore(0.7);
        current.setTimestamp(
                Instant.parse("2026-07-22T10:10:00Z")
        );

        VelocityResult result =
                calculator.calculate(
                        previous,
                        current
                );

        assertEquals(
                5.0,
                result.mentionsPerMinute()
        );

        assertEquals(
                0.5,
                result.mentionGrowth()
        );

        assertEquals(
                0.2,
                result.sentimentDelta(),
                0.0001
        );
    }
}