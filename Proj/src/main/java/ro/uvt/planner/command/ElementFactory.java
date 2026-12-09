package ro.uvt.planner.command;

import ro.uvt.planner.dto.NewElementRequest;
import ro.uvt.planner.model.*;

/** Simple Factory: builds the right class for a request. */
public final class ElementFactory {
    private ElementFactory() {
    }

    public static StudyElement create(NewElementRequest r) {
        if (r.type() == null || r.title() == null || r.title().isBlank()) {
            throw new IllegalArgumentException("type and title are required");
        }
        return switch (r.type()) {
            case SEMESTER -> new Semester(r.title());
            case SUBJECT -> new Subject(r.title(), r.examDate(), r.credits());
            case CHAPTER -> new Chapter(r.title());
            case NOTE -> new Note(r.title(), r.text());
            case LINK -> new Link(r.title(), r.url());
            case IMAGE -> new Image(r.title(), r.url());
            case TASK -> new StudyTask(r.title(),
                    r.plannedMinutes() == null ? 0 : r.plannedMinutes(),
                    r.progress() == null ? 0 : r.progress());
        };
    }
}
