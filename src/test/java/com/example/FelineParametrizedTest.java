package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import java.util.Arrays;
import java.util.Collection;
import static org.junit.Assert.assertEquals;

@RunWith(Parameterized.class)
public class FelineParametrizedTest {

    private final int expectedKittens;
    private final int kittensCount;

    public FelineParametrizedTest(int expectedKittens, int kittensCount) {
        this.expectedKittens = expectedKittens;
        this.kittensCount = kittensCount;
    }

    @Parameterized.Parameters(name = "Тестовые данные: ожидаемое количество котят {0}, переданное количество {1}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {1, 1},
                {3, 3},
                {5, 5},
                {0, 0}
        });
    }

    @Test
    public void testGetKittensWithParameters() {
        Feline feline = new Feline();
        assertEquals("Должен возвращать правильное количество котят",
                expectedKittens, feline.getKittens(kittensCount));
    }
}