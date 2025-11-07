package com.example;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.mockito.Mockito;
import static org.junit.Assert.*;
import static org.mockito.Mockito.when;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

@RunWith(Parameterized.class)
public class LionTest {

    private final String sex;
    private final boolean expectedHasMane;

    public LionTest(String sex, boolean expectedHasMane) {
        this.sex = sex;
        this.expectedHasMane = expectedHasMane;
    }

    @Parameterized.Parameters
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][] {
                {"Самец", true},
                {"Самка", false}
        });
    }

    @Test
    public void testDoesHaveMane() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Lion lion = new Lion(sex, feline);
        assertEquals("Грива должна соответствовать полу", expectedHasMane, lion.doesHaveMane());
    }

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

        Lion lion = new Lion(sex, feline);
        assertEquals("Должен возвращать количество котят", 1, lion.getKittens());
        Mockito.verify(feline, Mockito.times(1)).getKittens();
    }

    @Test
    public void testGetFood() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        List<String> expectedFood = Arrays.asList("Животные", "Птицы", "Рыба");
        when(feline.eatMeat()).thenReturn(expectedFood);

        Lion lion = new Lion(sex, feline);
        assertEquals("Лев должен есть мясо", expectedFood, lion.getFood());
        Mockito.verify(feline, Mockito.times(1)).eatMeat();
    }

    @Test(expected = Exception.class)
    public void testInvalidSex() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        new Lion("Неизвестный", feline);
    }
}