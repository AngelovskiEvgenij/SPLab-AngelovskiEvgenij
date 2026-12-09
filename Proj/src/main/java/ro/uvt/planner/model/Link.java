package ro.uvt.planner.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

/** Composite: a leaf. */
@Entity
public class Link extends StudyElement {
    @Column(name = "link_url", length = 2000)
    private String url;

    protected Link() {
    }

    public Link(String title, String url) {
        super(title);
        this.url = url;
    }

    @Override
    public ElementType getType() {
        return ElementType.LINK;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitLink(this);
    }

    public String getUrl() {
        return url;
    }
}
