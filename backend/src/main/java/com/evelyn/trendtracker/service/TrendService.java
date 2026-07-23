package com.evelyn.trendtracker.service;

import com.evelyn.trendtracker.model.Trend;
import com.evelyn.trendtracker.repository.TrendRepository;
import com.evelyn.trendtracker.repository.TrendSnapshotRepository;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Provides operations for managing tracked trends.
 *
 * Handles creation, retrieval, and lookup of trend entities
 * used throughout the analysis and visualization pipeline.
 */
@Service
public class TrendService {

    private final TrendRepository trendRepository;
    private final TrendSnapshotRepository snapshotRepository;

    public TrendService(
            TrendRepository trendRepository,
            TrendSnapshotRepository snapshotRepository
    ) {
        this.trendRepository = trendRepository;
        this.snapshotRepository = snapshotRepository;
    }


    public List<Trend> getTrends() {
        return trendRepository.findAll();
    }

    public List<Trend> getTrendingTopics() {

        return snapshotRepository.findTrendingTopics();

    }

    public Trend saveTrend(Trend trend) {
        return trendRepository.save(trend);
    }


    public Trend findOrCreateTrend(String keyword) {

        return trendRepository
                .findByKeyword(keyword)
                .orElseGet(() ->
                        trendRepository.save(
                                new Trend(keyword)
                        )
                );
    }
}