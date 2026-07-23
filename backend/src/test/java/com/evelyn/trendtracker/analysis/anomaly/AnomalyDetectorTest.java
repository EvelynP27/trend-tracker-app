package com.evelyn.trendtracker.analysis.anomaly;

import com.evelyn.trendtracker.config.AnomalyProperties;
import com.evelyn.trendtracker.model.TrendSnapshot;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests trend anomaly detection behavior.
 *
 * Verifies that significant changes in trend metrics are correctly
 * identified and classified as anomalies.
 */
class AnomalyDetectorTest {

    private AnomalyDetector createDetector() {

        AnomalyProperties properties =
                new AnomalyProperties();

        properties.setMentionMultiplier(2.0);

        return new AnomalyDetector(properties);
    }

    private TrendSnapshot snapshot(int mentions) {

        TrendSnapshot snapshot =
                new TrendSnapshot();

        snapshot.setMentionCount(mentions);

        return snapshot;
    }

    @Test
    void detectsMentionSpike() {

        AnomalyDetector detector =
                createDetector();

        List<TrendSnapshot> snapshots =
                List.of(
                        snapshot(100),
                        snapshot(120),
                        snapshot(300)
                );

        AnomalyResult result =
                detector.detect(snapshots);

        assertTrue(
                result.anomalous()
        );

        assertTrue(
                result.score() > 2.0
        );
    }

    @Test
    void doesNotDetectNormalGrowth() {

        AnomalyDetector detector =
                createDetector();

        List<TrendSnapshot> snapshots =
                List.of(
                        snapshot(100),
                        snapshot(120),
                        snapshot(150)
                );

        AnomalyResult result =
                detector.detect(snapshots);

        assertFalse(
                result.anomalous()
        );
    }

    @Test
    void requiresEnoughSnapshots() {

        AnomalyDetector detector =
                createDetector();

        List<TrendSnapshot> snapshots =
                List.of(
                        snapshot(100),
                        snapshot(200)
                );

        AnomalyResult result =
                detector.detect(snapshots);

        assertFalse(
                result.anomalous()
        );

        assertEquals(
                "Not enough data",
                result.explanation()
        );
    }
}