package com.english.practice.controller;

import com.english.practice.model.ApiResponse;
import com.english.practice.model.VocabEntry;
import com.english.practice.service.SentenceService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sentences")
@CrossOrigin(origins = "*")
public class SentenceController {

    private final SentenceService sentenceService;

    public SentenceController(SentenceService sentenceService) {
        this.sentenceService = sentenceService;
    }

    @GetMapping("/{grade}")
    public ApiResponse<VocabEntry> getSentences(@PathVariable int grade) {
        List<VocabEntry> items = sentenceService.getByGrade(grade);
        String label = grade + "年级";
        return new ApiResponse<>(grade, items.size(), label, items);
    }
}
