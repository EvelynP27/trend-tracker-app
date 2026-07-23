package com.evelyn.trendtracker.analysis.anomaly;

import com.evelyn.trendtracker.config.AnomalyProperties;
import com.evelyn.trendtracker.model.TrendSnapshot;
import org.springframework.stereotype.Component;
import java.util.List;

/**
 * Detects unusual changes in trend behavior.
 *
 * Compares current trend measurements against historical patterns
 * to identify potential anomalies.
 */
@Component
public class AnomalyDetector {

    private final AnomalyProperties properties;

    public AnomalyDetector(
            AnomalyProperties properties
    ) {
        this.properties = properties;
    }

    public AnomalyResult detect(
            List<TrendSnapshot> snapshots
    ) {

        if (snapshots.size() < 3) {

            return new AnomalyResult(
                    false,
                    0.0,
                    "Not enough data"
            );
        }

        TrendSnapshot current =
                snapshots.get(snapshots.size() - 1);

        double average =
                snapshots.stream()
                        .limit(snapshots.size() - 1)
                        .mapToInt(
                                TrendSnapshot::getMentionCount
                        )
                        .average()
                        .orElse(0);

        if (average == 0) {

            return new AnomalyResult(
                    false,
                    0.0,
                    "No historical mentions"
            );
        }

        double ratio =
                current.getMentionCount()
                        / average;

        if (ratio > properties.getMentionMultiplier()) {

            return new AnomalyResult(
                    true,
                    ratio,
                    "Mention volume increased more than 2x recent average"
            );
        }

        return new AnomalyResult(
                false,
                ratio,
                "No anomaly detected"
        );
    }
}