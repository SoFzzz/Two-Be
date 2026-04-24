package com.company.workflow.infrastructure;

import com.company.workflow.domain.DocumentWorkflow;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDocumentRepository {
    private final Map<String, DocumentWorkflow> database = new ConcurrentHashMap<>();

    public void save(DocumentWorkflow workflow) {
        database.put(workflow.getDocument().getId(), workflow);
    }

    public DocumentWorkflow findById(String id) {
        return database.get(id);
    }

    public List<DocumentWorkflow> findAll() {
        return new ArrayList<>(database.values());
    }
}
