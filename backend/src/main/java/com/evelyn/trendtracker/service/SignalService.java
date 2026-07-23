package com.evelyn.trendtracker.service;

import com.evelyn.trendtracker.analysis.anomaly.AnomalyDetector;
import com.evelyn.trendtracker.analysis.anomaly.AnomalyResult;
import com.evelyn.trendtracker.analysis.velocity.VelocityCalculator;
import com.evelyn.trendtracker.analysis.velocity.VelocityResult;
import com.evelyn.trendtracker.model.MarketSignal;
import com.evelyn.trendtracker.model.TrendSnapshot;
import com.evelyn.trendtracker.repository.TrendSnapshotRepository;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

/**
 * Generates market-style signals from historical trend data.
 *
 * Combines trend velocity, sentiment changes, and anomaly detection
 * results to produce recommendations such as BUY, SELL, or WATCH.
 */
@Service
public class SignalService {

    private final TrendSnapshotRepository snapshotRepository;
    private final VelocityCalculator velocityCalculator;
    private final AnomalyDetector anomalyDetector;

    public SignalService(
            TrendSnapshotRepository snapshotRepository,
            VelocityCalculator velocityCalculator,
            AnomalyDetector anomalyDetector
    ) {
        this.snapshotRepository = snapshotRepository;
        this.velocityCalculator = velocityCalculator;
        this.anomalyDetector = anomalyDetector;
    }

    public MarketSignal generateSignal(
            String keyword
    ) {

        List<TrendSnapshot> snapshots =
                snapshotRepository.findByTrendKeywordOrderByTimestampAsc(keyword);

        if (snapshots.size() < 2) {

            return new MarketSignal(
                    keyword,
                    "INSUFFICIENT_DATA",
                    0.0,
                    0.0,
                    0.0,
                    0.0,
                    false,
                    0.0,
                    List.of(
                            "At least two snapshots are required to generate a signal."
                    )
            );
        }

        TrendSnapshot previous =
                snapshots.get(snapshots.size() - 2);

        TrendSnapshot current =
                snapshots.get(snapshots.size() - 1);

        VelocityResult velocity =
                velocityCalculator.calculate(
                        previous,
                        current
                );

        double score =
                calculateScore(velocity);

        String recommendation;

        if (score > 0.2) {

            recommendation = "BUY";

        } else if (score < -0.2) {

            recommendation = "SELL";

        } else {

            recommendation = "WATCH";
        }

        AnomalyResult anomaly =
                anomalyDetector.detect(snapshots);

        List<String> reasons =
                generateReasons(
                        velocity,
                        anomaly
                );

        double confidence =
                Math.min(
                        Math.abs(score),
                        1.0
                );

        return new MarketSignal(
                keyword,
                recommendation,
                confidence,
                velocity.mentionsPerMinute(),
                velocity.mentionGrowth(),
                velocity.sentimentDelta(),
                anomaly.anomalous(),
                anomaly.score(),
                reasons
        );
    }

    private double calculateScore(
            VelocityResult velocity
    ) {

        return velocity.mentionGrowth() * 0.6
                + velocity.sentimentDelta() * 0.4;
    }

    private List<String> generateReasons(
            VelocityResult velocity,
            AnomalyResult anomaly
    ) {

        List<String> reasons =
                new ArrayList<>();

        if (velocity.mentionGrowth() > 0.2) {
            reasons.add(
                    "Mention volume increased more than 20%"
            );
        }

        if (velocity.sentimentDelta() > 0.1) {
            reasons.add(
                    "Positive sentiment is increasing"
            );
        }

        if (anomaly.anomalous()) {
            reasons.add(
                    anomaly.explanation()
            );
        }

        if (reasons.isEmpty()) {
            reasons.add(
                    "No significant trend changes detected"
            );
        }

        return reasons;
    }
}