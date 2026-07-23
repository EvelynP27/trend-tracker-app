package com.evelyn.trendtracker.service;

import com.evelyn.trendtracker.analysis.AnalysisResult;
import com.evelyn.trendtracker.analysis.TrendAnalyzer;
import com.evelyn.trendtracker.ingestion.IngestionPipeline;
import com.evelyn.trendtracker.model.Article;
import com.evelyn.trendtracker.repository.ArticleRepository;
import org.springframework.stereotype.Service;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * Coordinates the end-to-end trend ingestion workflow.
 *
 * Retrieves new articles from ingestion sources, analyzes their
 * keywords and sentiment, aggregates results by keyword, and
 * creates trend snapshots for downstream analysis.
 */
@Service
public class IngestionService {

    private final IngestionPipeline pipeline;
    private final TrendSnapshotService snapshotService;
    private final TrendAnalyzer trendAnalyzer;
    private final ArticleRepository articleRepository;

    public IngestionService(
            IngestionPipeline pipeline,
            TrendSnapshotService snapshotService,
            TrendAnalyzer trendAnalyzer,
            ArticleRepository articleRepository
    ) {
        this.pipeline = pipeline;
        this.snapshotService = snapshotService;
        this.trendAnalyzer = trendAnalyzer;
        this.articleRepository = articleRepository;
    }

    public void ingest() {

        List<Article> articles =
                pipeline.run();

        Map<String, List<AnalysisResult>> grouped =
                new HashMap<>();

        for (Article article : articles) {

            if (articleRepository.existsByUrl(article.getUrl())) {
                continue;
            }

            article.setScrapedAt(Instant.now());

            articleRepository.save(article);

            List<AnalysisResult> results =
                    trendAnalyzer.analyze(article);

            for (AnalysisResult result : results) {

                grouped
                        .computeIfAbsent(
                                result.keyword(),
                                k -> new ArrayList<>()
                        )
                        .add(result);
            }
        }

        for (Map.Entry<String, List<AnalysisResult>> entry
                : grouped.entrySet()) {

            String keyword = entry.getKey();

            List<AnalysisResult> results =
                    entry.getValue();

            int mentionCount =
                    results.size();

            double sentiment =
                    results.stream()
                            .mapToDouble(
                                    AnalysisResult::sentimentScore
                            )
                            .average()
                            .orElse(0.5);

            snapshotService.saveSnapshot(
                    keyword,
                    "RSS",
                    mentionCount,
                    sentiment
            );
        }
    }
}