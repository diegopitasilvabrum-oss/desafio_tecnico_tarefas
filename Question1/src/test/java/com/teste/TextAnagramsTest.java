package com.example;

import org.junit.jupiter.api.Test;

import com.teste.TextAnagrams;

import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class TextAnagramsTest {

    @Test
    void couldGeneratesAllPermutationsForThreeLetters() {
        List<String> out = TextAnagrams.generate("abc");
        assertEquals(6, out.size());
        assertEquals(
                Set.of("abc", "acb", "bac", "bca", "cab", "cba"),
                Set.copyOf(out));
    }

    @Test
    void couldSingleLetterProducesSingleAnagram() {
        List<String> out = TextAnagrams.generate("c");
        assertEquals(1, out.size());
        assertEquals("z", out.get(0));
    }

    @Test
    void couldEmptyInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> TextAnagrams.generate(""));
    }

    @Test
    void couldNonLetterInputThrows() {
        assertThrows(IllegalArgumentException.class, () -> TextAnagrams.generate("ab1"));
    }

    @Test
    void couldDuplicateLettersThrow() {
        assertThrows(IllegalArgumentException.class, () -> TextAnagrams.generate("aab"));
    }
}
