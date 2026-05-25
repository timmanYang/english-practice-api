package com.english.practice.model;

import java.util.List;

public class ApiResponse<T> {
    private int grade;
    private int count;
    private String label;
    private List<T> items;

    public ApiResponse() {
    }

    public ApiResponse(int grade, int count, String label, List<T> items) {
        this.grade = grade;
        this.count = count;
        this.label = label;
        this.items = items;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public List<T> getItems() {
        return items;
    }

    public void setItems(List<T> items) {
        this.items = items;
    }
}
