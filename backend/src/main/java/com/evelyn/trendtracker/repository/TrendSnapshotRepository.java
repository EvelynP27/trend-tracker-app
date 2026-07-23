package com.evelyn.trendtracker.repository;

import com.evelyn.trendtracker.model.Trend;
import com.evelyn.trendtracker.model.TrendSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

/**
 * Provides database operations for trend history snapshots.
 *
 * Supports retrieving historical trend measurements used for
 * visualization, velocity calculations, and signal generation.
 */
public interface TrendSnapshotRepository
        extends JpaRepository<TrendSnapshot, Long> {

    List<TrendSnapshot>
    findByTrendKeywordOrderByTimestampAsc(
            String keyword
    );

    @Query("""
        SELECT ts.trend
        FROM TrendSnapshot ts
        WHERE ts.timestamp = (
            SELECT MAX(ts2.timestamp)
            FROM TrendSnapshot ts2
            WHERE ts2.trend = ts.trend
        )
        ORDER BY ts.mentionCount DESC
    """)
    List<Trend> findTrendingTopics();
}