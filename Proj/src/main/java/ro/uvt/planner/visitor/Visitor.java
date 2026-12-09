package ro.uvt.planner.visitor;

import ro.uvt.planner.model.*;

/** Visitor: one method for each concrete element. T is the result type. */
public interface Visitor<T> {
    T visitSemester(Semester semester);
    T visitSubject(Subject subject);
    T visitChapter(Chapter chapter);
    T visitNote(Note note);
    T visitLink(Link link);
    T visitImage(Image image);
    T visitStudyTask(StudyTask task);
}
