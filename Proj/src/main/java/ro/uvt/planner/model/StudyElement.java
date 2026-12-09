package ro.uvt.planner.model;

import jakarta.persistence.*;
import ro.uvt.planner.visitor.Visitor;

/** Composite: the "Component" role. Every node of the tree is a StudyElement. */
@Entity
@Table(name = "study_element")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class StudyElement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    // an element has at most one parent
    @ManyToOne(fetch = FetchType.LAZY)
    private CompositeElement parent;

    protected StudyElement() {
    }

    protected StudyElement(String title) {
        this.title = title;
    }

    public abstract ElementType getType();

    public abstract <T> T accept(Visitor<T> visitor);

    /** Leaves cannot have children; composites override this. */
    public void add(StudyElement child) {
        throw new IllegalArgumentException(getType() + " cannot have children");
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    void setParent(CompositeElement parent) {
        this.parent = parent;
    }
}
