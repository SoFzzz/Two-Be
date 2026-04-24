package com.company.workflow.application;

import com.company.workflow.domain.Document;
import com.company.workflow.domain.DocumentWorkflow;
import com.company.workflow.infrastructure.InMemoryDocumentRepository;
import java.util.List;
import java.util.UUID;

public class DocumentOrchestrator {
    private final InMemoryDocumentRepository repository;

    public DocumentOrchestrator(InMemoryDocumentRepository repository) {
        this.repository = repository;
        createDocument("Q1 Financial Report", "Alice Johnson");
        createDocument("Marketing Strategy 2026", "Bob Smith");
    }

    public String createDocument(String title, String author) {
        String id = UUID.randomUUID().toString().substring(0, 8);
        DocumentWorkflow workflow = new DocumentWorkflow(new Document(id, title, author));
        repository.save(workflow);
        return id;
    }

    public DocumentWorkflow submitDocument(String documentId) {
        DocumentWorkflow workflow = repository.findById(documentId);
        if (workflow != null) {
            workflow.submitForApproval();
            repository.save(workflow);
        }
        return workflow;
    }

    public DocumentWorkflow approveDocument(String documentId) {
        DocumentWorkflow workflow = repository.findById(documentId);
        if (workflow != null) {
            workflow.approveDocument();
            repository.save(workflow);
        }
        return workflow;
    }

    public DocumentWorkflow rejectDocument(String documentId) {
        DocumentWorkflow workflow = repository.findById(documentId);
        if (workflow != null) {
            workflow.rejectDocument();
            repository.save(workflow);
        }
        return workflow;
    }

    public List<DocumentWorkflow> getAllDocuments() {
        return repository.findAll();
    }
}
