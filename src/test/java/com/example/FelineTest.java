package com.example;

import org.junit.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.*;

public class FelineTest {

    @Test
    public void testEatMeat() throws Exception {
        Feline feline = new Feline();
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        assertEquals("Хищник должен есть мясо", expectedFood, feline.eatMeat());
    }

    @Test
    public void testGetFamily() {
        Feline feline = new Feline();
        assertEquals("Семейство должно быть Кошачьи", "Кошачьи", feline.getFamily());
    }

    @Test
    public void testGetKittensWithoutParameters() {
        Feline feline = new Feline();
        assertEquals("Должен возвращать 1 котенка по умолчанию", 1, feline.getKittens());
    }

    @Test
    public void testGetFoodForHerbivore() throws Exception {
        Feline feline = new Feline();
        List<String> expectedFood = Arrays.asList("Трава", "Различные растения");
        assertEquals("Травоядное должно есть растения", expectedFood, feline.getFood("Травоядное"));
    }

    @Test(expected = Exception.class)
    public void testGetFoodWithUnknownType() throws Exception {
        Feline feline = new Feline();
        feline.getFood("Неизвестный");
    }

    @Test
    public void testGetFoodWithUnknownAnimalKind() {
        Feline feline = new Feline();
        Exception exception = assertThrows(Exception.class, () -> {
            feline.getFood("Неизвестный");
        });
        assertEquals("Неизвестный вид животного, используйте значение Травоядное или Хищник", exception.getMessage());
    }

    @Test
    public void testGetFoodWithNull() {
        Feline feline = new Feline();
        Exception exception = assertThrows(Exception.class, () -> {
            feline.getFood(null);
        });
        assertTrue(exception.getMessage().contains("Неизвестный вид животного"));
    }
}