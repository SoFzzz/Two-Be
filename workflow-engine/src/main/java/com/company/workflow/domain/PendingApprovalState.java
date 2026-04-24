package com.company.workflow.domain;

public class PendingApprovalState implements DocumentState {
    @Override
    public void submit(DocumentWorkflow workflow) {
        throw new IllegalStateException("Document is already submitted and pending approval.");
    }

    @Override
    public void approve(DocumentWorkflow workflow) {
        workflow.transitionTo(new ApprovedState());
    }

    @Override
    public void reject(DocumentWorkflow workflow) {
        workflow.transitionTo(new RejectedState());
    }

    @Override
    public String getStageName() {
        return "PendingApproval";
    }
}
