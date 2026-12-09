package ro.uvt.planner.model;

import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

import java.time.LocalDate;

@Entity
public class Subject extends CompositeElement {
    private LocalDate examDate;
    private Integer credits;

    protected Subject() {
    }

    public Subject(String title, LocalDate examDate, Integer credits) {
        super(title);
        this.examDate = examDate;
        this.credits = credits;
    }

    @Override
    protected boolean accepts(ElementType childType) {
        return childType == ElementType.CHAPTER;
    }

    @Override
    public ElementType getType() {
        return ElementType.SUBJECT;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitSubject(this);
    }

    public LocalDate getExamDate() {
        return examDate;
    }

    public Integer getCredits() {
        return credits;
    }
}
