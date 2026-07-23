package com.evelyn.trendtracker.analysis;

import java.util.Set;

/**
 * Provides common words that should be ignored during keyword extraction.
 *
 * Filtering stop words reduces noise and improves the quality of
 * extracted trend keywords.
 */
public class StopWords {

    public static final Set<String> WORDS = Set.of(
            "the",
            "and",
            "for",
            "with",
            "this",
            "that",
            "from",
            "have",
            "will",
            "are",
            "was",
            "what",
            "they",
            "been",
            "also",
            "more",
            "after",
            "every",
            "just",
            "like",
            "could",
            "would",
            "said",
            "says",
            "using",
            "used",
            "new",
            "first",
            "one",
            "two",
            "many",
            "much"
    );
}