package ro.uvt.planner.command;

import ro.uvt.planner.dto.Summary;
import ro.uvt.planner.model.ElementType;
import ro.uvt.planner.model.StudyElement;
import ro.uvt.planner.model.Subject;
import ro.uvt.planner.persistence.ElementRepository;
import ro.uvt.planner.visitor.SummaryVisitor;

import org.hibernate.Hibernate;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class SummaryCommand implements Command<Summary> {
    private final ElementRepository repository;
    private final Long id;

    public SummaryCommand(ElementRepository repository, Long id) {
        this.repository = repository;
        this.id = id;
    }

    @Override
    public Summary execute() {
        StudyElement element = repository.findById(id)
                .orElseThrow(() -> new ElementNotFoundException(id));
        SummaryVisitor visitor = new SummaryVisitor();
        element.accept(visitor);

        int planned = visitor.getPlannedMinutes();
        int done = visitor.getDoneMinutes();
        int remaining = planned - done;
        int percent = planned == 0 ? 0 : (int) Math.round(100.0 * done / planned);

        Long days = null;
        Integer perDay = null;
        if (element.getType() == ElementType.SUBJECT) {
            LocalDate exam = ((Subject) Hibernate.unproxy(element)).getExamDate();
            if (exam != null) {
                days = ChronoUnit.DAYS.between(LocalDate.now(), exam);
                if (days >= 0) {
                    // exam today: everything that remains is for today
                    perDay = (int) Math.ceil((double) remaining / Math.max(days, 1));
                }
            }
        }
        return new Summary(element.getTitle(), planned, done, remaining, percent, days, perDay);
    }
}
