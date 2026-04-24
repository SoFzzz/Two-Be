package com.company.workflow.domain;

public class DraftState implements DocumentState {
    @Override
    public void submit(DocumentWorkflow workflow) {
        workflow.transitionTo(new PendingApprovalState());
    }

    @Override
    public void approve(DocumentWorkflow workflow) {
        throw new IllegalStateException("A draft cannot be approved directly. It must be submitted first.");
    }

    @Override
    public void reject(DocumentWorkflow workflow) {
        throw new IllegalStateException("A draft cannot be rejected. It must be submitted first.");
    }

    @Override
    public String getStageName() {
        return "Draft";
    }
}
