package com.evelyn.trendtracker.scheduler;

import com.evelyn.trendtracker.service.IngestionService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Schedules periodic trend ingestion tasks.
 *
 * Automatically triggers the ingestion pipeline at configured
 * intervals to keep trend data up to date.
 */
@Component
public class TrendScheduler {

    private final IngestionService ingestionService;

    private static final Logger log =
            LoggerFactory.getLogger(TrendScheduler.class);

    public TrendScheduler(
            IngestionService ingestionService
    ) {
        this.ingestionService = ingestionService;
    }

    @Scheduled(fixedRate = 600000)
    public void collectTrends() {

        log.info("Running scheduled ingestion...");

        ingestionService.ingest();
    }
}