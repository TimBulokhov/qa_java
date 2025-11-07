package com.example;

import org.junit.Test;
import org.mockito.Mockito;
import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.List;

public class LionTest {

    @Test
    public void testLionConstructorWithNullSex() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion(null, feline);
        });
        assertTrue(exception.getMessage().contains("Используйте допустимые значения пола животного"));
    }

    @Test
    public void testLionConstructorWithEmptySex() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Exception exception = assertThrows(Exception.class, () -> {
            new Lion("", feline);
        });
        assertTrue(exception.getMessage().contains("Используйте допустимые значения пола животного"));
    }

    @Test
    public void testGetKittens() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        when(feline.getKittens()).thenReturn(1);

        Lion lion = new Lion("Самец", feline);
        assertEquals("Должен возвращать количество котят", 1, lion.getKittens());
    }

    @Test
    public void testGetFood() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);

        Lion lion = new Lion("Самец", feline);
        assertEquals("Лев должен есть мясо", expectedFood, lion.getFood());
    }

    @Test(expected = Exception.class)
    public void testInvalidSex() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        new Lion("Неизвестный", feline);
    }
}