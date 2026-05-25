package com.english.practice.service;

import com.english.practice.model.VocabEntry;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SentenceService {

    private static final Logger log = LoggerFactory.getLogger(SentenceService.class);
    private final Map<String, List<VocabEntry>> data = new ConcurrentHashMap<>();

    @PostConstruct
    void load() {
        try {
            var mapper = new ObjectMapper();
            var resource = new ClassPathResource("data/sentences.json");
            Map<String, List<VocabEntry>> loaded = mapper.readValue(
                    resource.getInputStream(),
                    new TypeReference<>() {
                    });
            data.putAll(loaded);
            log.info("Loaded sentences for grades: {}", data.keySet());
        } catch (IOException e) {
            log.error("Failed to load sentences.json", e);
        }
    }

    public List<VocabEntry> getByGrade(int grade) {
        return data.getOrDefault(String.valueOf(grade), Collections.emptyList());
    }

    public int countByGrade(int grade) {
        return getByGrade(grade).size();
    }
}
