package com.company.workflow.domain;

public class ApprovedState implements DocumentState {
    @Override
    public void submit(DocumentWorkflow workflow) {
        throw new IllegalStateException("Document is already approved.");
    }

    @Override
    public void approve(DocumentWorkflow workflow) {
        throw new IllegalStateException("Document is already approved.");
    }

    @Override
    public void reject(DocumentWorkflow workflow) {
        throw new IllegalStateException("Cannot reject an already approved document.");
    }

    @Override
    public String getStageName() {
        return "Approved";
    }
}
