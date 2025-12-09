package com.feefo.normaliser;

import org.junit.jupiter.api.Test;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ValidationTest {

    @Test
    void nullInputReturnsNull() {
        Normaliser n = new Normaliser();
        assertNull(n.normalise(null));
    }

    @Test
    void blankInputReturnsNull() {
        Normaliser n = new Normaliser();
        assertNull(n.normalise("   "));
    }

    @Test
    void emptyRepositoryReturnsNull() {

        // simple test double (fake)
        TitleRepository emptyRepo = new TitleRepository() {
            @Override
            public List<String> getTitles() {
                return List.of();
            }
        };

        JobTitleMatcher matcher =
                new JobTitleMatcher(emptyRepo, new DiceCoefficientSimilarity());

        assertNull(matcher.findBestMatch("Engineer"));
    }
}
