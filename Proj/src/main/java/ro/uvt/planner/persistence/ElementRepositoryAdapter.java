package ro.uvt.planner.persistence;

import org.springframework.stereotype.Repository;
import ro.uvt.planner.model.StudyElement;

import java.util.List;
import java.util.Optional;

/** Adapter: Spring Data JPA -> ElementRepository. */
@Repository
public class ElementRepositoryAdapter implements ElementRepository {
    private final SpringDataElementRepository jpa;

    public ElementRepositoryAdapter(SpringDataElementRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public StudyElement save(StudyElement element) {
        return jpa.save(element);
    }

    @Override
    public Optional<StudyElement> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public List<StudyElement> findRoots() {
        return jpa.findByParentIsNullOrderById();
    }
}
