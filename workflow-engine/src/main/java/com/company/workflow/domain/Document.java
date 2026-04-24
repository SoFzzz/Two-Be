package com.company.workflow.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Document {
    private final String id;
    private final String title;
    private final String author;
    private final LocalDateTime creationDate;

    public Document(String id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.creationDate = LocalDateTime.now();
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public String getFormattedCreationDate() {
        return creationDate.format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"));
    }
}
