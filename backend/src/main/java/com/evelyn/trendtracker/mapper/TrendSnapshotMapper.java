package com.evelyn.trendtracker.mapper;

import com.evelyn.trendtracker.dto.TrendSnapshotResponse;
import com.evelyn.trendtracker.model.TrendSnapshot;
import org.springframework.stereotype.Component;

/**
 * Converts trend snapshot entities into API response objects.
 *
 * Keeps database models separate from objects exposed through
 * the application's REST API.
 */
@Component
public class TrendSnapshotMapper {

    public TrendSnapshotResponse toResponse(
            TrendSnapshot snapshot
    ) {

        return new TrendSnapshotResponse(
                snapshot.getTimestamp(),
                snapshot.getSource(),
                snapshot.getMentionCount(),
                snapshot.getSentimentScore()
        );
    }
}