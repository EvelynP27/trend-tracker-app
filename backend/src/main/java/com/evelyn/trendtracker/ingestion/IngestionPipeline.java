package com.evelyn.trendtracker.ingestion;

import com.evelyn.trendtracker.model.Article;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Executes the article collection pipeline.
 *
 * Coordinates multiple trend sources and returns newly collected
 * articles that can be analyzed and stored by the ingestion service.
 */
@Service
public class IngestionPipeline {

    private final List<TrendSource> sources;

    public IngestionPipeline(
            List<TrendSource> sources
    ) {
        this.sources = sources;
    }

    public List<Article> run() {

        return sources.stream()
                .flatMap(source ->
                        source.fetch().stream()
                )
                .toList();
    }
}