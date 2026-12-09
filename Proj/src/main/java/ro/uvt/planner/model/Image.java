package ro.uvt.planner.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

/** Composite: a leaf. */
@Entity
public class Image extends StudyElement {
    @Column(name = "image_url", length = 2000)
    private String url;

    protected Image() {
    }

    public Image(String title, String url) {
        super(title);
        this.url = url;
    }

    @Override
    public ElementType getType() {
        return ElementType.IMAGE;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitImage(this);
    }

    public String getUrl() {
        return url;
    }
}
