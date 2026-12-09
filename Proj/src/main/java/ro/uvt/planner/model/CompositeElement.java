package ro.uvt.planner.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/** Composite: a node that holds other elements. */
@Entity
public abstract class CompositeElement extends StudyElement {
    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id")
    private List<StudyElement> children = new ArrayList<>();

    protected CompositeElement() {
    }

    protected CompositeElement(String title) {
        super(title);
    }

    protected abstract boolean accepts(ElementType childType);

    @Override
    public void add(StudyElement child) {
        if (!accepts(child.getType())) {
            throw new IllegalArgumentException(getType() + " cannot contain " + child.getType());
        }
        child.setParent(this);
        children.add(child);
    }

    public List<StudyElement> getChildren() {
        return children;
    }
}
