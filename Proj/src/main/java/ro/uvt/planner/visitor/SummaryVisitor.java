package ro.uvt.planner.visitor;

import ro.uvt.planner.model.*;

/** Visitor: walks the tree and adds up the study time. */
public class SummaryVisitor implements Visitor<Void> {
    private int plannedMinutes;
    private double doneMinutes;

    @Override
    public Void visitSemester(Semester semester) {
        return visitChildren(semester);
    }

    @Override
    public Void visitSubject(Subject subject) {
        return visitChildren(subject);
    }

    @Override
    public Void visitChapter(Chapter chapter) {
        return visitChildren(chapter);
    }

    @Override
    public Void visitNote(Note note) {
        return null; // no study time
    }

    @Override
    public Void visitLink(Link link) {
        return null;
    }

    @Override
    public Void visitImage(Image image) {
        return null;
    }

    @Override
    public Void visitStudyTask(StudyTask task) {
        plannedMinutes += task.getPlannedMinutes();
        doneMinutes += task.getPlannedMinutes() * task.getProgress() / 100.0;
        return null;
    }

    private Void visitChildren(CompositeElement element) {
        element.getChildren().forEach(child -> child.accept(this));
        return null;
    }

    public int getPlannedMinutes() {
        return plannedMinutes;
    }

    public int getDoneMinutes() {
        return (int) Math.round(doneMinutes);
    }
}
