package com.feefo.normaliser;

import java.util.HashSet;
import java.util.Set;

public class DiceCoefficientSimilarity implements StringSimilarity {
    @Override
    public double score(String a, String b) {
        if (a == null || b == null) return 0.0;

        String s1 = a.toLowerCase().trim();
        String s2 = b.toLowerCase().trim();

        if (s1.isEmpty() || s2.isEmpty()) return 0.0;

        Set<String> bigrams1 = buildBigrams(s1);
        Set<String> bigrams2 = buildBigrams(s2);

        int intersection =0;
        for (String bg : bigrams1) {
            if (bigrams2.contains(bg)) {
                intersection++;
            }
        }

        return (2.0 * intersection) / (bigrams1.size() + bigrams2.size());
    }

    private Set<String> buildBigrams(String input) {
        Set<String> result = new HashSet<>();

        for (int i = 0; i < input.length() -1; i++) {
            result.add(input.substring(i, i+2));
        }

        return result;
    }
}
