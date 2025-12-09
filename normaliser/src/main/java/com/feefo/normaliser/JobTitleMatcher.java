package com.feefo.normaliser;

import java.util.List;
import java.util.Objects;

public class JobTitleMatcher {

    private final TitleRepository repository;
    private final StringSimilarity similarity;

    public JobTitleMatcher(TitleRepository repository, StringSimilarity similarity) {
        this.repository = Objects.requireNonNull(repository);
        this.similarity = Objects.requireNonNull(similarity);
    }

    public String findBestMatch(String input) {
        if (input == null || input.isBlank()) return null;

        String cleaned = input.trim().toLowerCase();
        List<String> titles = repository.getTitles();

        if (titles == null || titles.isEmpty()) return null;

        double bestScore = 0.0;
        String bestMatch = null;

        for (String title : titles) {
            if (title == null || title.isBlank()) continue;

            double score = similarity.score(cleaned, title.toLowerCase());

            if (score > bestScore) {
                bestScore = score;
                bestMatch = title;
            }
        }

        return bestMatch;
    }
}
