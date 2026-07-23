package com.evelyn.trendtracker.controller;

import com.evelyn.trendtracker.dto.TrendSnapshotResponse;
import com.evelyn.trendtracker.model.Article;
import com.evelyn.trendtracker.model.MarketSignal;
import com.evelyn.trendtracker.model.Trend;
import com.evelyn.trendtracker.repository.ArticleRepository;
import com.evelyn.trendtracker.service.IngestionService;
import com.evelyn.trendtracker.service.SignalService;
import com.evelyn.trendtracker.service.TrendService;
import com.evelyn.trendtracker.service.TrendSnapshotService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * REST controller for trend-related operations.
 *
 * Provides endpoints for retrieving trends, viewing historical
 * snapshots, generating signals, and triggering article ingestion.
 */
@RestController
@RequestMapping("/api/trends")
public class TrendController {

    private final TrendService service;
    private final TrendSnapshotService snapshotService;
    private final IngestionService ingestionService;
    private final SignalService signalService;
    private final ArticleRepository articleRepository;

    public TrendController(
            TrendService service,
            IngestionService ingestionService,
            TrendSnapshotService snapshotService,
            SignalService signalService,
            ArticleRepository articleRepository
    ) {
        this.service = service;
        this.ingestionService = ingestionService;
        this.snapshotService = snapshotService;
        this.signalService = signalService;
        this.articleRepository = articleRepository;
    }

    @GetMapping
    public List<Trend> getTrends() {return service.getTrendingTopics();}

    @GetMapping("/articles")
    public List<Article> getArticles() {
        return articleRepository.findAll();
    }

    @GetMapping("/{keyword}/timeline")
    public List<TrendSnapshotResponse> timeline(
            @PathVariable String keyword
    ) {

        return snapshotService.getTimeline(keyword);
    }

    @GetMapping("/{keyword}/signal")
    public MarketSignal signal(
            @PathVariable String keyword
    ) {

        return signalService.generateSignal(keyword);

    }

    @PostMapping("/ingest")
    public void ingest() {

        ingestionService.ingest();

    }

    @PostMapping
    public Trend createTrend(
            @RequestBody Trend trend
    ) {
        return service.saveTrend(trend);
    }
}