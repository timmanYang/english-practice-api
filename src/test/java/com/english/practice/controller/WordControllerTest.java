package com.english.practice.controller;

import com.english.practice.model.VocabEntry;
import com.english.practice.service.WordService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(WordController.class)
class WordControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private WordService wordService;

    @Test
    void shouldReturnWordsForGrade() throws Exception {
        var items = List.of(new VocabEntry("hello", "你好"), new VocabEntry("good", "好的"));
        when(wordService.getByGrade(3)).thenReturn(items);
        when(wordService.countByGrade(3)).thenReturn(2);

        mockMvc.perform(get("/api/words/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.grade").value(3))
                .andExpect(jsonPath("$.count").value(2))
                .andExpect(jsonPath("$.label").value("3年级"))
                .andExpect(jsonPath("$.items[0].en").value("hello"))
                .andExpect(jsonPath("$.items[1].zh").value("好的"));
    }

    @Test
    void shouldReturnEmptyForUnknownGrade() throws Exception {
        when(wordService.getByGrade(99)).thenReturn(List.of());
        when(wordService.countByGrade(99)).thenReturn(0);

        mockMvc.perform(get("/api/words/99"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0))
                .andExpect(jsonPath("$.items").isEmpty());
    }
}
