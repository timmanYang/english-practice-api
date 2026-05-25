package com.english.practice.controller;

import com.english.practice.service.ReadingService;
import com.english.practice.service.SentenceService;
import com.english.practice.service.WordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(GradeController.class)
class GradeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WordService wordService;

    @MockitoBean
    private SentenceService sentenceService;

    @MockitoBean
    private ReadingService readingService;

    @Test
    void shouldReturnAllGrades() throws Exception {
        when(wordService.countByGrade(3)).thenReturn(10);
        when(sentenceService.countByGrade(3)).thenReturn(5);
        when(readingService.countByGrade(3)).thenReturn(2);
        when(wordService.countByGrade(4)).thenReturn(10);
        when(sentenceService.countByGrade(4)).thenReturn(5);
        when(readingService.countByGrade(4)).thenReturn(2);
        when(wordService.countByGrade(5)).thenReturn(10);
        when(sentenceService.countByGrade(5)).thenReturn(5);
        when(readingService.countByGrade(5)).thenReturn(2);
        when(wordService.countByGrade(6)).thenReturn(10);
        when(sentenceService.countByGrade(6)).thenReturn(5);
        when(readingService.countByGrade(6)).thenReturn(2);

        mockMvc.perform(get("/api/grades"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(4))
                .andExpect(jsonPath("$[0].grade").value(3))
                .andExpect(jsonPath("$[0].label").value("三年级"))
                .andExpect(jsonPath("$[1].grade").value(4))
                .andExpect(jsonPath("$[3].grade").value(6));
    }
}
