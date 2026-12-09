package ro.uvt.planner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.planner.command.CommandExecutor;
import ro.uvt.planner.command.SummaryCommand;
import ro.uvt.planner.dto.Summary;
import ro.uvt.planner.persistence.ElementRepository;

@RestController
public class SummaryController {
    private final ElementRepository repository;
    private final CommandExecutor executor;

    public SummaryController(ElementRepository repository, CommandExecutor executor) {
        this.repository = repository;
        this.executor = executor;
    }

    @GetMapping("/elements/{id}/summary")
    public Summary summary(@PathVariable("id") Long id) {
        return executor.run(new SummaryCommand(repository, id));
    }
}
