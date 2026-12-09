package ro.uvt.planner.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

/** Composite: a leaf. */
@Entity
public class Note extends StudyElement {
    @Column(name = "note_text", length = 2000)
    private String text;

    protected Note() {
    }

    public Note(String title, String text) {
        super(title);
        this.text = text;
    }

    @Override
    public ElementType getType() {
        return ElementType.NOTE;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitNote(this);
    }

    public String getText() {
        return text;
    }
}
