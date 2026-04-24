package com.company.workflow.domain;

public interface DocumentState {
    void submit(DocumentWorkflow workflow);
    void approve(DocumentWorkflow workflow);
    void reject(DocumentWorkflow workflow);
    String getStageName();
}
