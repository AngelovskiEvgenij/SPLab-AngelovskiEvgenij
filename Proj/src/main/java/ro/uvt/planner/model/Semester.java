package ro.uvt.planner.model;

import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

@Entity
public class Semester extends CompositeElement {
    protected Semester() {
    }

    public Semester(String title) {
        super(title);
    }

    @Override
    protected boolean accepts(ElementType childType) {
        return childType == ElementType.SUBJECT;
    }

    @Override
    public ElementType getType() {
        return ElementType.SEMESTER;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitSemester(this);
    }
}
