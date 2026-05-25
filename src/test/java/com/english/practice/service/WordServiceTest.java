package com.english.practice.service;

import com.english.practice.model.VocabEntry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class WordServiceTest {

    @Autowired
    private WordService wordService;

    @Test
    void shouldLoadWordsForAllGrades() {
        assertAll(
                () -> assertFalse(wordService.getByGrade(3).isEmpty()),
                () -> assertFalse(wordService.getByGrade(4).isEmpty()),
                () -> assertFalse(wordService.getByGrade(5).isEmpty()),
                () -> assertFalse(wordService.getByGrade(6).isEmpty())
        );
    }

    @Test
    void shouldReturnExpectedWordCount() {
        assertEquals(179, wordService.countByGrade(3));
        assertEquals(139, wordService.countByGrade(4));
        assertEquals(160, wordService.countByGrade(5));
        assertEquals(161, wordService.countByGrade(6));
    }

    @Test
    void shouldReturnValidVocabEntries() {
        List<VocabEntry> words = wordService.getByGrade(3);
        assertFalse(words.isEmpty());
        for (VocabEntry w : words) {
            assertNotNull(w.getEn(), "en should not be null");
            assertNotNull(w.getZh(), "zh should not be null");
            assertFalse(w.getEn().isBlank(), "en should not be blank");
            assertFalse(w.getZh().isBlank(), "zh should not be blank");
        }
    }

    @Test
    void shouldReturnEmptyForUnknownGrade() {
        assertTrue(wordService.getByGrade(99).isEmpty());
        assertEquals(0, wordService.countByGrade(99));
    }
}
