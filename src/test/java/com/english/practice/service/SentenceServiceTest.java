package com.english.practice.service;

import com.english.practice.model.VocabEntry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SentenceServiceTest {

    @Autowired
    private SentenceService sentenceService;

    @Test
    void shouldLoadSentencesForAllGrades() {
        assertAll(
                () -> assertFalse(sentenceService.getByGrade(3).isEmpty()),
                () -> assertFalse(sentenceService.getByGrade(4).isEmpty()),
                () -> assertFalse(sentenceService.getByGrade(5).isEmpty()),
                () -> assertFalse(sentenceService.getByGrade(6).isEmpty())
        );
    }

    @Test
    void shouldReturnExpectedSentenceCount() {
        assertEquals(122, sentenceService.countByGrade(3));
        assertEquals(111, sentenceService.countByGrade(4));
        assertEquals(86, sentenceService.countByGrade(5));
        assertEquals(138, sentenceService.countByGrade(6));
    }

    @Test
    void shouldReturnValidVocabEntries() {
        List<VocabEntry> sentences = sentenceService.getByGrade(3);
        assertFalse(sentences.isEmpty());
        for (VocabEntry s : sentences) {
            assertNotNull(s.getEn());
            assertNotNull(s.getZh());
            assertFalse(s.getEn().isBlank());
            assertFalse(s.getZh().isBlank());
        }
    }

    @Test
    void shouldReturnEmptyForUnknownGrade() {
        assertTrue(sentenceService.getByGrade(99).isEmpty());
    }
}
