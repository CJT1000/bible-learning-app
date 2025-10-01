package com.bibleapp.service;

import com.bibleapp.model.Verse;
import java.util.ArrayList;
import java.util.List;

public class VerseService {
    private List<Verse> verses = new ArrayList<>();

    public void addVerse(Verse verse) {
        verses.add(verse);
    }

    public List<Verse> getAllVerses() {
        return verses;
    }

    public void markAsLearned(int id) {
        verses.stream()
                .filter(v -> v.getId() == id)
                .forEach(v -> v.setLearned(true));
    }
}