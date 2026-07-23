package com.evelyn.trendtracker.service;

import com.evelyn.trendtracker.dto.TrendSnapshotResponse;
import com.evelyn.trendtracker.mapper.TrendSnapshotMapper;
import com.evelyn.trendtracker.model.Trend;
import com.evelyn.trendtracker.model.TrendSnapshot;
import com.evelyn.trendtracker.repository.TrendSnapshotRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;

/**
 * Manages trend snapshot creation and retrieval.
 *
 * Converts aggregated trend measurements into persistent snapshots
 * that are used for timelines, velocity calculations, and analysis.
 */
@Service
public class TrendSnapshotService {

    private final TrendSnapshotRepository snapshotRepository;
    private final TrendService trendService;
    private final TrendSnapshotMapper mapper;

    public TrendSnapshotService(
            TrendSnapshotRepository snapshotRepository,
            TrendService trendService,
            TrendSnapshotMapper mapper
    ) {
        this.snapshotRepository = snapshotRepository;
        this.trendService = trendService;
        this.mapper = mapper;
    }

    public TrendSnapshot saveSnapshot(
            String keyword,
            String source,
            int mentionCount,
            double sentimentScore
    ) {

        Trend trend = trendService.findOrCreateTrend(keyword);

        TrendSnapshot snapshot = new TrendSnapshot();

        snapshot.setTrend(trend);
        snapshot.setSource(source);
        snapshot.setTimestamp(Instant.now());
        snapshot.setMentionCount(mentionCount);
        snapshot.setSentimentScore(sentimentScore);

        return snapshotRepository.save(snapshot);
    }

    public List<TrendSnapshotResponse> getTimeline(String keyword) {
        return snapshotRepository.findByTrendKeywordOrderByTimestampAsc(keyword)
                .stream()
                .map(mapper::toResponse)
                .toList();
    }
}