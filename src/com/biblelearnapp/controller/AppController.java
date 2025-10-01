package com.bibleapp.controller;

import com.bibleapp.model.Verse;
import com.bibleapp.service.VerseService;
import java.util.Scanner;

public class AppController {
    private VerseService verseService = new VerseService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        System.out.println("Welcome to Bible Learning App MVP!");
        verseService.addVerse(new Verse(1, "John 3:16"));
        verseService.addVerse(new Verse(2, "Psalm 23:1"));

        while (true) {
            System.out.println("\nMenu: 1) List Verses 2) Mark Learned 3) Exit");
            int choice = scanner.nextInt();
            switch (choice) {
                case 1 -> verseService.getAllVerses().forEach(v ->
                        System.out.println(v.getId() + ": " + v.getText() + " (Learned: " + v.isLearned() + ")"));
                case 2 -> {
                    System.out.print("Enter verse ID to mark as learned: ");
                    int id = scanner.nextInt();
                    verseService.markAsLearned(id);
                }
                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
                }
            }
        }
    }
}