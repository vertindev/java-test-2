package com.example.testing;

import net.jqwik.api.ForAll;
import net.jqwik.api.Property;
import net.jqwik.api.constraints.IntRange;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class MathFunctionsPropertiesTest {

    @Property(tries = 1000)
    void doublingIsMonotonicForNonNegativeNumbers(
            @ForAll @IntRange(min = 0, max = Integer.MAX_VALUE / 2) int value) {
        int doubled = MathFunctions.multiplyByTwo(value);
        assertTrue(doubled >= value, "O resultado deve ser >= ao valor original");
    }

    @Property(tries = 1000)
    void doublingKeepsEvenNumbersEven(@ForAll @IntRange(min = Integer.MIN_VALUE / 2, max = Integer.MAX_VALUE / 2) int value) {
        // Gera um número par: se x for par, então multiplyByTwo(x) também será par
        int evenNumber = value * 2; // Garante que é par
        int doubled = MathFunctions.multiplyByTwo(evenNumber);
        assertTrue(doubled % 2 == 0, "Se x for par, então multiplyByTwo(x) também deve ser par");
    }
}

