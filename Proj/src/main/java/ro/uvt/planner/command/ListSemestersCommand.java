package ro.uvt.planner.command;

import ro.uvt.planner.dto.ElementView;
import ro.uvt.planner.persistence.ElementRepository;

import java.util.List;

public class ListSemestersCommand implements Command<List<ElementView>> {
    private final ElementRepository repository;

    public ListSemestersCommand(ElementRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<ElementView> execute() {
        return repository.findRoots().stream()
                .map(e -> new ElementView(e.getId(), e.getType(), e.getTitle(), null, null))
                .toList();
    }
}
