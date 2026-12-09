package ro.uvt.planner.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import ro.uvt.planner.command.AddElementCommand;
import ro.uvt.planner.command.CommandExecutor;
import ro.uvt.planner.dto.NewElementRequest;
import ro.uvt.planner.persistence.ElementRepository;

import java.util.Map;

@RestController
public class AddController {
    private final ElementRepository repository;
    private final CommandExecutor executor;

    public AddController(ElementRepository repository, CommandExecutor executor) {
        this.repository = repository;
        this.executor = executor;
    }

    @PostMapping("/semesters")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Long> addSemester(@RequestBody NewElementRequest request) {
        return Map.of("id", executor.run(new AddElementCommand(repository, null, request)));
    }

    @PostMapping("/elements/{id}/children")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Long> addChild(@PathVariable("id") Long id, @RequestBody NewElementRequest request) {
        return Map.of("id", executor.run(new AddElementCommand(repository, id, request)));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> badRequest(IllegalArgumentException e) {
        return Map.of("error", e.getMessage());
    }
}
