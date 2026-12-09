package ro.uvt.planner.persistence;

import ro.uvt.planner.model.StudyElement;

import java.util.List;
import java.util.Optional;

/** The interface the application depends on (it does not know about Spring Data). */
public interface ElementRepository {
    StudyElement save(StudyElement element);
    Optional<StudyElement> findById(Long id);
    List<StudyElement> findRoots();
}
