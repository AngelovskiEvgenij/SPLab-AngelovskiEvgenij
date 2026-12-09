package ro.uvt.planner.command;

import ro.uvt.planner.dto.NewElementRequest;
import ro.uvt.planner.model.ElementType;
import ro.uvt.planner.model.StudyElement;
import ro.uvt.planner.persistence.ElementRepository;

/** Adds a semester (parentId == null) or a child of an existing element. */
public class AddElementCommand implements Command<Long> {
    private final ElementRepository repository;
    private final Long parentId;
    private final NewElementRequest request;

    public AddElementCommand(ElementRepository repository, Long parentId, NewElementRequest request) {
        this.repository = repository;
        this.parentId = parentId;
        this.request = request;
    }

    @Override
    public Long execute() {
        StudyElement element = ElementFactory.create(request);
        if (parentId == null) {
            if (element.getType() != ElementType.SEMESTER) {
                throw new IllegalArgumentException("Only a SEMESTER can be a root");
            }
        } else {
            StudyElement parent = repository.findById(parentId)
                    .orElseThrow(() -> new ElementNotFoundException(parentId));
            parent.add(element);
        }
        return repository.save(element).getId();
    }
}
