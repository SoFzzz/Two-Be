package com.company.workflow.web;

import com.company.workflow.application.DocumentOrchestrator;
import com.company.workflow.infrastructure.InMemoryDocumentRepository;
import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinThymeleaf;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.templateresolver.ClassLoaderTemplateResolver;
import io.javalin.http.staticfiles.Location;

public class ServerApplication {
    public static void main(String[] args) {
        ClassLoaderTemplateResolver resolver = new ClassLoaderTemplateResolver();
        resolver.setPrefix("/templates/");
        resolver.setSuffix(".html");
        resolver.setCharacterEncoding("UTF-8");

        TemplateEngine engine = new TemplateEngine();
        engine.setTemplateResolver(resolver);

        InMemoryDocumentRepository repository = new InMemoryDocumentRepository();
        DocumentOrchestrator orchestrator = new DocumentOrchestrator(repository);
        DocumentController controller = new DocumentController(orchestrator);

        Javalin app = Javalin.create(config -> {
            config.fileRenderer(new JavalinThymeleaf(engine));
            config.staticFiles.add("/static", Location.CLASSPATH);
        }).start(8080);

        app.get("/", controller::renderDashboard);
        app.post("/documents/{id}/submit", controller::handleSubmit);
        app.post("/documents/{id}/approve", controller::handleApprove);
        app.post("/documents/{id}/reject", controller::handleReject);
    }
}
