package com.english.practice.model;

public class GradeInfo {
    private int grade;
    private String label;
    private int wordCount;
    private int sentenceCount;
    private int readingCount;

    public GradeInfo() {
    }

    public GradeInfo(int grade, String label, int wordCount, int sentenceCount, int readingCount) {
        this.grade = grade;
        this.label = label;
        this.wordCount = wordCount;
        this.sentenceCount = sentenceCount;
        this.readingCount = readingCount;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getWordCount() {
        return wordCount;
    }

    public void setWordCount(int wordCount) {
        this.wordCount = wordCount;
    }

    public int getSentenceCount() {
        return sentenceCount;
    }

    public void setSentenceCount(int sentenceCount) {
        this.sentenceCount = sentenceCount;
    }

    public int getReadingCount() {
        return readingCount;
    }

    public void setReadingCount(int readingCount) {
        this.readingCount = readingCount;
    }
}
