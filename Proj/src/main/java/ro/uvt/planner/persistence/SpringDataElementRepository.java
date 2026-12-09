package ro.uvt.planner.persistence;

import org.springframework.data.jpa.repository.JpaRepository;
import ro.uvt.planner.model.StudyElement;

import java.util.List;

public interface SpringDataElementRepository extends JpaRepository<StudyElement, Long> {
    List<StudyElement> findByParentIsNullOrderById();
}
