package com.english.practice.controller;

import com.english.practice.model.GradeInfo;
import com.english.practice.service.ReadingService;
import com.english.practice.service.SentenceService;
import com.english.practice.service.WordService;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/grades")
@CrossOrigin(origins = "*")
public class GradeController {

    private final WordService wordService;
    private final SentenceService sentenceService;
    private final ReadingService readingService;

    public GradeController(WordService wordService, SentenceService sentenceService, ReadingService readingService) {
        this.wordService = wordService;
        this.sentenceService = sentenceService;
        this.readingService = readingService;
    }

    @GetMapping
    public List<GradeInfo> getGrades() {
        Map<Integer, String> labels = new LinkedHashMap<>();
        labels.put(3, "三年级");
        labels.put(4, "四年级");
        labels.put(5, "五年级");
        labels.put(6, "六年级");

        return labels.entrySet().stream()
                .map(e -> new GradeInfo(
                        e.getKey(),
                        e.getValue(),
                        wordService.countByGrade(e.getKey()),
                        sentenceService.countByGrade(e.getKey()),
                        readingService.countByGrade(e.getKey())))
                .toList();
    }
}
