package com.english.practice.service;

import com.english.practice.model.VocabEntry;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ReadingServiceTest {

    @Autowired
    private ReadingService readingService;

    @Test
    void shouldLoadReadingsForAllGrades() {
        assertAll(
                () -> assertFalse(readingService.getByGrade(3).isEmpty()),
                () -> assertFalse(readingService.getByGrade(4).isEmpty()),
                () -> assertFalse(readingService.getByGrade(5).isEmpty()),
                () -> assertFalse(readingService.getByGrade(6).isEmpty())
        );
    }

    @Test
    void shouldReturnExpectedReadingCount() {
        assertEquals(15, readingService.countByGrade(3));
        assertEquals(15, readingService.countByGrade(4));
        assertEquals(15, readingService.countByGrade(5));
        assertEquals(15, readingService.countByGrade(6));
    }

    @Test
    void shouldReturnValidVocabEntries() {
        List<VocabEntry> readings = readingService.getByGrade(3);
        assertFalse(readings.isEmpty());
        for (VocabEntry r : readings) {
            assertNotNull(r.getEn());
            assertNotNull(r.getZh());
            assertFalse(r.getEn().isBlank());
            assertFalse(r.getZh().isBlank());
        }
    }

    @Test
    void shouldReturnEmptyForUnknownGrade() {
        assertTrue(readingService.getByGrade(99).isEmpty());
    }
}
