package ro.uvt.planner.visitor;

import ro.uvt.planner.dto.ElementView;
import ro.uvt.planner.model.*;

import java.util.List;

/** Visitor: turns the tree into the structure sent to the client. */
public class TreeViewVisitor implements Visitor<ElementView> {
    @Override
    public ElementView visitSemester(Semester semester) {
        return node(semester, null);
    }

    @Override
    public ElementView visitSubject(Subject subject) {
        String details = "examen: " + (subject.getExamDate() == null ? "-" : subject.getExamDate())
                + ", credite: " + (subject.getCredits() == null ? "-" : subject.getCredits());
        return node(subject, details);
    }

    @Override
    public ElementView visitChapter(Chapter chapter) {
        return node(chapter, null);
    }

    @Override
    public ElementView visitNote(Note note) {
        return leaf(note, note.getText());
    }

    @Override
    public ElementView visitLink(Link link) {
        return leaf(link, link.getUrl());
    }

    @Override
    public ElementView visitImage(Image image) {
        return leaf(image, image.getUrl());
    }

    @Override
    public ElementView visitStudyTask(StudyTask task) {
        return leaf(task, task.getPlannedMinutes() + " min, " + task.getProgress() + "%");
    }

    private ElementView node(CompositeElement element, String details) {
        List<ElementView> children = element.getChildren().stream()
                .map(child -> child.accept(this))
                .toList();
        return new ElementView(element.getId(), element.getType(), element.getTitle(), details, children);
    }

    private ElementView leaf(StudyElement element, String details) {
        return new ElementView(element.getId(), element.getType(), element.getTitle(), details, null);
    }
}
