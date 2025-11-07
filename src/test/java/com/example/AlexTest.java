package com.example;

import org.junit.Test;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

public class AlexTest {

    @Test
    public void testGetFriends() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        List<String> expectedFriends = Arrays.asList("Марти", "Глория", "Мелман");
        assertEquals("Друзья Алекса должны быть правильными", expectedFriends, alex.getFriends());
    }

    @Test
    public void testGetPlaceOfLiving() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        assertEquals("Алекс должен жить в Нью-Йоркском зоопарке",
                "Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void testGetKittens() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        assertEquals("У Алекса не должно быть котят", 0, alex.getKittens());
    }

    @Test
    public void testDoesHaveMane() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        Alex alex = new Alex(feline);

        assertEquals("Алекс должен быть самцом с гривой", true, alex.doesHaveMane());
    }

    @Test
    public void testGetFood() throws Exception {
        Feline feline = Mockito.mock(Feline.class);
        when(feline.eatMeat()).thenReturn(Arrays.asList("Животные", "Птицы", "Рыба"));

        Alex alex = new Alex(feline);
        assertEquals("Алекс должен есть мясо", Arrays.asList("Животные", "Птицы", "Рыба"), alex.getFood());
    }
}