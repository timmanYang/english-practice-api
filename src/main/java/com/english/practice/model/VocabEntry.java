package com.english.practice.model;

import java.util.Objects;

public class VocabEntry {
    private String en;
    private String zh;

    public VocabEntry() {
    }

    public VocabEntry(String en, String zh) {
        this.en = en;
        this.zh = zh;
    }

    public String getEn() {
        return en;
    }

    public void setEn(String en) {
        this.en = en;
    }

    public String getZh() {
        return zh;
    }

    public void setZh(String zh) {
        this.zh = zh;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        VocabEntry that = (VocabEntry) o;
        return Objects.equals(en, that.en) && Objects.equals(zh, that.zh);
    }

    @Override
    public int hashCode() {
        return Objects.hash(en, zh);
    }
}
