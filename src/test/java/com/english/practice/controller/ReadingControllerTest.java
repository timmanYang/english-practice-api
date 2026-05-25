package com.english.practice.controller;

import com.english.practice.model.VocabEntry;
import com.english.practice.service.ReadingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReadingController.class)
class ReadingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ReadingService readingService;

    @Test
    void shouldReturnReadingsForGrade() throws Exception {
        var items = List.of(new VocabEntry("The sun is shining.", "阳光明媚。"));
        when(readingService.getByGrade(3)).thenReturn(items);
        when(readingService.countByGrade(3)).thenReturn(1);

        mockMvc.perform(get("/api/readings/3"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.grade").value(3))
                .andExpect(jsonPath("$.count").value(1))
                .andExpect(jsonPath("$.items[0].en").value("The sun is shining."));
    }

    @Test
    void shouldReturnEmptyForUnknownGrade() throws Exception {
        when(readingService.getByGrade(99)).thenReturn(List.of());

        mockMvc.perform(get("/api/readings/99"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.count").value(0));
    }
}
