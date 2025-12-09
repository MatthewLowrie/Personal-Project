package com.feefo.normaliser;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class NormaliserTest {

    @ParameterizedTest
    @CsvSource({
            "Java engineer,Software engineer",
            "C# engineer,Software engineer",
            "Chief Accountant,Accountant",
            "Accountant,Accountant"
    })
    void testNormaliser(String input, String expected) {
        Normaliser n = new Normaliser();
        Assertions.assertEquals(expected, n.normalise(input));
    }
}
