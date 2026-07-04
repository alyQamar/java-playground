package com.alyqamar.records;

import java.time.LocalDate;

public record Task(String title, LocalDate createdAt) {
    Task(String title){
        this(title, LocalDate.now());
    }

}
