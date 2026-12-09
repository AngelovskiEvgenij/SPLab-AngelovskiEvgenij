package ro.uvt.planner.model;

import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

@Entity
public class Chapter extends CompositeElement {
    protected Chapter() {
    }

    public Chapter(String title) {
        super(title);
    }

    @Override
    protected boolean accepts(ElementType childType) {
        return childType == ElementType.NOTE || childType == ElementType.LINK
                || childType == ElementType.IMAGE || childType == ElementType.TASK;
    }

    @Override
    public ElementType getType() {
        return ElementType.CHAPTER;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitChapter(this);
    }
}
