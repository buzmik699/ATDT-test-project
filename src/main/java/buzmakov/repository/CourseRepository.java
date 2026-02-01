package buzmakov.repository;

import buzmakov.model.Course;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    Optional<Course> findByTitle(String title);
    boolean existsByTitle(String title);
    void deleteByTitle(String title);
}

