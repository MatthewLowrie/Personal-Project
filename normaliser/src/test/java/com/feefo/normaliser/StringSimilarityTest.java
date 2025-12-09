package com.feefo.normaliser;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringSimilarityTest {

    @Test
    void scoreReturnsHigherForSimilarWords() {
        DiceCoefficientSimilarity sim = new DiceCoefficientSimilarity();

        double s1 = sim.score("engineer", "engineer");
        double s2 = sim.score("engineer", "manager");

        assertTrue(s1 > s2);
    }
}
