package ro.uvt.planner.model;

import jakarta.persistence.Entity;
import ro.uvt.planner.visitor.Visitor;

/** Composite: the leaf that carries the numbers used by the summary. */
@Entity
public class StudyTask extends StudyElement {
    private Integer plannedMinutes;
    private Integer progress; // 0..100

    protected StudyTask() {
    }

    public StudyTask(String title, int plannedMinutes, int progress) {
        super(title);
        if (plannedMinutes <= 0) {
            throw new IllegalArgumentException("plannedMinutes must be positive");
        }
        if (progress < 0 || progress > 100) {
            throw new IllegalArgumentException("progress must be between 0 and 100");
        }
        this.plannedMinutes = plannedMinutes;
        this.progress = progress;
    }

    @Override
    public ElementType getType() {
        return ElementType.TASK;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visitStudyTask(this);
    }

    public int getPlannedMinutes() {
        return plannedMinutes;
    }

    public int getProgress() {
        return progress;
    }
}
