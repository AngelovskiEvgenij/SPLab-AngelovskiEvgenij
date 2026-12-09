package ro.uvt.planner.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import ro.uvt.planner.command.CommandExecutor;
import ro.uvt.planner.command.ListSemestersCommand;
import ro.uvt.planner.command.ViewTreeCommand;
import ro.uvt.planner.dto.ElementView;
import ro.uvt.planner.persistence.ElementRepository;

import java.util.List;

@RestController
public class ViewController {
    private final ElementRepository repository;
    private final CommandExecutor executor;

    public ViewController(ElementRepository repository, CommandExecutor executor) {
        this.repository = repository;
        this.executor = executor;
    }

    @GetMapping("/semesters")
    public List<ElementView> semesters() {
        return executor.run(new ListSemestersCommand(repository));
    }

    @GetMapping("/semesters/{id}")
    public ElementView tree(@PathVariable("id") Long id) {
        return executor.run(new ViewTreeCommand(repository, id));
    }
}
