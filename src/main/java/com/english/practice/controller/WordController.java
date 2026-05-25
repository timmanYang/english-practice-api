package com.english.practice.controller;

import com.english.practice.model.ApiResponse;
import com.english.practice.model.VocabEntry;
import com.english.practice.service.WordService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/words")
@CrossOrigin(origins = "*")
public class WordController {

    private final WordService wordService;

    public WordController(WordService wordService) {
        this.wordService = wordService;
    }

    @GetMapping("/{grade}")
    public ApiResponse<VocabEntry> getWords(@PathVariable int grade) {
        List<VocabEntry> items = wordService.getByGrade(grade);
        String label = grade + "年级";
        return new ApiResponse<>(grade, items.size(), label, items);
    }
}
