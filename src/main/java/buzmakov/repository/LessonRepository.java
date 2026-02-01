package buzmakov.repository;

import buzmakov.model.Lesson;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LessonRepository extends JpaRepository<Lesson, Integer> {
    List<Lesson> findByCourseId(Integer courseId);
    Optional<Lesson> findByTitle(String title);
    void deleteByTitle(String title);
}

