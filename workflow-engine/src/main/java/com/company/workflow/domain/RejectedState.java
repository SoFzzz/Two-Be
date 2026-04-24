package com.company.workflow.domain;

public class RejectedState implements DocumentState {
    @Override
    public void submit(DocumentWorkflow workflow) {
        throw new IllegalStateException("Document is rejected. Create a new draft.");
    }

    @Override
    public void approve(DocumentWorkflow workflow) {
        throw new IllegalStateException("Cannot approve a rejected document.");
    }

    @Override
    public void reject(DocumentWorkflow workflow) {
        throw new IllegalStateException("Document is already rejected.");
    }

    @Override
    public String getStageName() {
        return "Rejected";
    }
}
