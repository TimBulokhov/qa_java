package com.example;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;
import java.util.Arrays;
import java.util.List;
import static org.junit.Assert.assertEquals;
import static org.mockito.Mockito.when;

public class AlexTest {

    private Feline feline;
    private Alex alex;

    @Before
    public void setUp() throws Exception {
        feline = Mockito.mock(Feline.class);
        alex = new Alex(feline);
    }

    @Test
    public void testGetFriends() throws Exception {
        List<String> expectedFriends = Arrays.asList("Марти", "Глория", "Мелман");
        assertEquals("Друзья Алекса должны быть правильными", expectedFriends, alex.getFriends());
    }

    @Test
    public void testGetPlaceOfLiving() throws Exception {
        assertEquals("Алекс должен жить в Нью-Йоркском зоопарке",
                "Нью-Йоркский зоопарк", alex.getPlaceOfLiving());
    }

    @Test
    public void testGetKittens() throws Exception {
        assertEquals("У Алекса не должно быть котят", 0, alex.getKittens());
    }

    @Test
    public void testDoesHaveMane() throws Exception {
        assertEquals("Алекс должен быть самцом с гривой", true, alex.doesHaveMane());
    }

    @Test
    public void testGetFood() throws Exception {
        when(feline.eatMeat()).thenReturn(Arrays.asList("Животные", "Птицы", "Рыба"));
        assertEquals("Алекс должен есть мясо", Arrays.asList("Животные", "Птицы", "Рыба"), alex.getFood());
    }
}