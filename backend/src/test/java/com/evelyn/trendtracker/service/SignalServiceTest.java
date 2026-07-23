package com.evelyn.trendtracker.service;

import com.evelyn.trendtracker.analysis.anomaly.AnomalyDetector;
import com.evelyn.trendtracker.analysis.anomaly.AnomalyResult;
import com.evelyn.trendtracker.analysis.velocity.VelocityCalculator;
import com.evelyn.trendtracker.analysis.velocity.VelocityResult;
import com.evelyn.trendtracker.model.MarketSignal;
import com.evelyn.trendtracker.model.TrendSnapshot;
import com.evelyn.trendtracker.repository.TrendSnapshotRepository;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests market signal generation from trend metrics.
 *
 * Verifies that velocity, sentiment, and anomaly information
 * are correctly converted into recommendations.
 */
class SignalServiceTest {

    @Test
    void generatesBuySignalForPositiveTrend() {

        TrendSnapshotRepository repository =
                mock(TrendSnapshotRepository.class);

        VelocityCalculator velocityCalculator =
                mock(VelocityCalculator.class);

        AnomalyDetector anomalyDetector =
                mock(AnomalyDetector.class);

        when(
                repository.findByTrendKeywordOrderByTimestampAsc(
                        "openai"
                )
        ).thenReturn(
                List.of(
                        new TrendSnapshot(),
                        new TrendSnapshot()
                )
        );

        when(
                velocityCalculator.calculate(
                        any(),
                        any()
                )
        ).thenReturn(
                new VelocityResult(
                        10.0,
                        0.5,
                        0.2
                )
        );

        when(
                anomalyDetector.detect(
                        anyList()
                )
        ).thenReturn(
                new AnomalyResult(
                        false,
                        1.2,
                        "No anomaly detected"
                )
        );

        SignalService service =
                new SignalService(
                        repository,
                        velocityCalculator,
                        anomalyDetector
                );

        MarketSignal signal =
                service.generateSignal(
                        "openai"
                );

        assertEquals(
                "BUY",
                signal.getRecommendation()
        );

        assertTrue(
                signal.getConfidence() > 0
        );

        assertTrue(
                signal.getReasons()
                        .contains(
                                "Mention volume increased more than 20%"
                        )
        );
    }

    @Test
    void returnsInsufficientDataWithoutTwoSnapshots() {

        TrendSnapshotRepository repository =
                mock(TrendSnapshotRepository.class);

        VelocityCalculator velocityCalculator =
                mock(VelocityCalculator.class);

        AnomalyDetector anomalyDetector =
                mock(AnomalyDetector.class);

        when(
                repository.findByTrendKeywordOrderByTimestampAsc(
                        "openai"
                )
        ).thenReturn(
                List.of(
                        new TrendSnapshot()
                )
        );

        SignalService service =
                new SignalService(
                        repository,
                        velocityCalculator,
                        anomalyDetector
                );

        MarketSignal signal =
                service.generateSignal(
                        "openai"
                );

        assertEquals(
                "INSUFFICIENT_DATA",
                signal.getRecommendation()
        );

        assertEquals(
                0.0,
                signal.getConfidence()
        );
    }
}