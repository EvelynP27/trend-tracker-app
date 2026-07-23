package com.evelyn.trendtracker.analysis;

import org.springframework.stereotype.Component;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Extracts candidate trend keywords from article content.
 *
 * Uses tokenization and stop-word filtering to identify relevant
 * terms that may represent emerging topics.
 */
@Component
public class KeywordExtractor {

    public List<String> extract(
            String title,
            String text
    ) {

        String combined =
                title + " " + text;

        Map<String, Long> frequency =
                Arrays.stream(
                                combined
                                        .toLowerCase()
                                        .replaceAll("[^a-z0-9 ]", "")
                                        .split("\\s+")
                        )
                        .filter(word ->
                                word.length() > 3
                        )
                        .filter(word ->
                                !word.matches("\\d+")
                        )
                        .filter(word ->
                                !StopWords.WORDS.contains(word)
                        )
                        .collect(
                                Collectors.groupingBy(
                                        word -> word,
                                        Collectors.counting()
                                )
                        );

        return frequency.entrySet()
                .stream()
                .sorted(
                        Map.Entry
                                .<String, Long>comparingByValue()
                                .reversed()
                )
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();
    }
}