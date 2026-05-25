package com.english.practice.controller;

import com.english.practice.model.ApiResponse;
import com.english.practice.model.VocabEntry;
import com.english.practice.service.ReadingService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/readings")
@CrossOrigin(origins = "*")
public class ReadingController {

    private final ReadingService readingService;

    public ReadingController(ReadingService readingService) {
        this.readingService = readingService;
    }

    @GetMapping("/{grade}")
    public ApiResponse<VocabEntry> getReadings(@PathVariable int grade) {
        List<VocabEntry> items = readingService.getByGrade(grade);
        String label = grade + "年级";
        return new ApiResponse<>(grade, items.size(), label, items);
    }
}
