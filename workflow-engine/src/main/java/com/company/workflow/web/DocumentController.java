package com.company.workflow.web;

import com.company.workflow.application.DocumentOrchestrator;
import com.company.workflow.domain.DocumentWorkflow;
import io.javalin.http.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class DocumentController {
    private final DocumentOrchestrator orchestrator;

    public DocumentController(DocumentOrchestrator orchestrator) {
        this.orchestrator = orchestrator;
    }

    public void renderDashboard(Context ctx) {
        List<DocumentWorkflow> allDocs = orchestrator.getAllDocuments();
        
        long total = allDocs.size();
        long approved = allDocs.stream().filter(d -> d.getCurrentState().getStageName().equals("Approved")).count();
        long pending = allDocs.stream().filter(d -> d.getCurrentState().getStageName().equals("PendingApproval")).count();
        long rejected = allDocs.stream().filter(d -> d.getCurrentState().getStageName().equals("Rejected")).count();

        List<String> recentActivity = new ArrayList<>();
        for (DocumentWorkflow doc : allDocs) {
            for (String event : doc.getHistory()) {
                recentActivity.add("Doc " + doc.getDocument().getId() + ": " + event.substring(event.indexOf("-") + 2) + " (" + event.substring(0, event.indexOf("-") - 1) + ")");
            }
        }
        
        List<String> topActivity = recentActivity.stream().limit(8).collect(Collectors.toList());

        ctx.render("dashboard.html", Map.of(
            "documents", allDocs,
            "totalDocs", total,
            "approvedDocs", approved,
            "pendingDocs", pending,
            "rejectedDocs", rejected,
            "recentActivity", topActivity
        ));
    }

    public void handleSubmit(Context ctx) {
        String id = ctx.pathParam("id");
        var workflow = orchestrator.submitDocument(id);
        ctx.render("fragments/document-card.html", Map.of("doc", workflow));
    }

    public void handleApprove(Context ctx) {
        String id = ctx.pathParam("id");
        var workflow = orchestrator.approveDocument(id);
        ctx.render("fragments/document-card.html", Map.of("doc", workflow));
    }

    public void handleReject(Context ctx) {
        String id = ctx.pathParam("id");
        var workflow = orchestrator.rejectDocument(id);
        ctx.render("fragments/document-card.html", Map.of("doc", workflow));
    }
}
