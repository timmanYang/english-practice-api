package com.english.practice.controller;

import com.english.practice.model.VocabEntry;
import com.english.practice.service.SentenceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(SentenceController.class)
class SentenceControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private SentenceService sentenceService;

    @Test
    void shouldReturnSentencesForGrade() throws Exception {
        var items = List.of(new VocabEntry("Hello!", "你好！"));
        when(sentenceService.getByGrade(3)).thenReturn(items);
        when(sentenceService.countByGrade(3)).thenReturn(1);

        mockMvc.perform(get("/api/sentences/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.grade").value(3))
                .andExpect(jsonPath("$.count").value(1))
                .andExpect(jsonPath("$.items[0].en").value("Hello!"));
    }

    @Test
    void shouldReturnEmptyForUnknownGrade() throws Exception {
        when(sentenceService.getByGrade(99)).thenReturn(List.of());

        mockMvc.perform(get("/api/sentences/99"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0));
    }
}
