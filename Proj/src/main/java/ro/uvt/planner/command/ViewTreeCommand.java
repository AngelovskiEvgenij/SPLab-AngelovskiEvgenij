package ro.uvt.planner.command;

import ro.uvt.planner.dto.ElementView;
import ro.uvt.planner.persistence.ElementRepository;
import ro.uvt.planner.visitor.TreeViewVisitor;

public class ViewTreeCommand implements Command<ElementView> {
    private final ElementRepository repository;
    private final Long id;

    public ViewTreeCommand(ElementRepository repository, Long id) {
        this.repository = repository;
        this.id = id;
    }

    @Override
    public ElementView execute() {
        return repository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException(id))
                .accept(new TreeViewVisitor());
    }
}
