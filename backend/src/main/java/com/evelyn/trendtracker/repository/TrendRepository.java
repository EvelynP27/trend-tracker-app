package com.evelyn.trendtracker.repository;

import com.evelyn.trendtracker.model.Trend;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Provides database operations for tracked trends.
 *
 * Handles persistence and lookup of trend keywords.
 */
public interface TrendRepository
        extends JpaRepository<Trend, Long> {

    Optional<Trend> findByKeyword(String keyword);
}