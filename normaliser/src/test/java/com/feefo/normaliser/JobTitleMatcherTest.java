package com.feefo.normaliser;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class JobTitleMatcherTest {

    @Test
    void choosesHighestScore() {

        // Fake repository with controlled titles
        TitleRepository repo = new TitleRepository() {
            @Override
            public List<String> getTitles() {
                return List.of("Architect", "Software engineer");
            }
        };

        // Fake similarity that gives predictable results
        StringSimilarity fakeSimilarity = new StringSimilarity() {
            @Override
            public double score(String input, String candidate) {
                input = input.toLowerCase();
                candidate = candidate.toLowerCase();

                if (candidate.equals("architect")) {
                    return 0.1;   // deliberately low
                }
                if (candidate.equals("software engineer")) {
                    return 0.9;   // deliberately strong match
                }
                return 0.0;
            }
        };

        JobTitleMatcher matcher = new JobTitleMatcher(repo, fakeSimilarity);

        String result = matcher.findBestMatch("Java engineer");

        assertEquals("Software engineer", result);
    }
}
