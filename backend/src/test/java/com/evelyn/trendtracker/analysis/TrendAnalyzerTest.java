package com.evelyn.trendtracker.analysis;

import com.evelyn.trendtracker.model.Article;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Tests article analysis and keyword extraction behavior.
 *
 * Verifies that articles are converted into analysis results
 * containing extracted keywords and sentiment information.
 */
class TrendAnalyzerTest {

    @Test
    void analyzesArticleAndProducesKeywordSentimentResults() {

        KeywordExtractor keywordExtractor =
                mock(KeywordExtractor.class);

        SentimentAnalyzer sentimentAnalyzer =
                mock(SentimentAnalyzer.class);

        when(
                keywordExtractor.extract(
                        anyString(),
                        anyString()
                )
        ).thenReturn(
                List.of(
                        "openai"
                )
        );

        when(
                sentimentAnalyzer.analyze(
                        anyString()
                )
        ).thenReturn(
                0.8
        );

        TrendAnalyzer analyzer =
                new TrendAnalyzer(
                        sentimentAnalyzer,
                        keywordExtractor
                );

        Article article =
                new Article();

        article.setTitle(
                "OpenAI releases new AI model"
        );

        article.setText(
                "OpenAI released a powerful new model today."
        );

        List<AnalysisResult> results =
                analyzer.analyze(article);

        assertEquals(
                1,
                results.size()
        );

        AnalysisResult result =
                results.get(0);

        assertEquals(
                "openai",
                result.keyword()
        );

        assertEquals(
                0.8,
                result.sentimentScore()
        );
    }
}