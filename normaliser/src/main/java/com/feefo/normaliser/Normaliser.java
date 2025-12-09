package com.feefo.normaliser;

public class Normaliser {
    private final JobTitleMatcher matcher;

    public Normaliser() {
        this.matcher = new JobTitleMatcher(
                new StaticTitleRepository(),
                new DiceCoefficientSimilarity()
        );
    }

    public String normalise(String input) {
        return matcher.findBestMatch(input);
    }
}