package com.company.workflow.domain;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class DocumentWorkflow {
    private DocumentState currentState;
    private final Document document;
    private LocalDateTime lastUpdated;
    private final List<String> history;

    public DocumentWorkflow(Document document) {
        this.document = document;
        this.history = new ArrayList<>();
        this.lastUpdated = LocalDateTime.now();
        this.currentState = new DraftState();
        addHistory("Document created as Draft");
    }

    public void submitForApproval() {
        currentState.submit(this);
    }

    public void approveDocument() {
        currentState.approve(this);
    }

    public void rejectDocument() {
        currentState.reject(this);
    }

    protected void transitionTo(DocumentState nextState) {
        this.currentState = nextState;
        this.lastUpdated = LocalDateTime.now();
        addHistory("Transitioned to " + nextState.getStageName());
    }

    private void addHistory(String event) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MMM dd, HH:mm"));
        this.history.add(0, timestamp + " - " + event); // Latest first
    }

    public DocumentState getCurrentState() {
        return currentState;
    }

    public Document getDocument() {
        return document;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }

    public String getFormattedLastUpdated() {
        return lastUpdated.format(DateTimeFormatter.ofPattern("MMM dd, yyyy HH:mm"));
    }

    public List<String> getHistory() {
        return history;
    }
}
