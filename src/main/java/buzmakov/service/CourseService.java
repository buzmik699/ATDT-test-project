package buzmakov.service;

import buzmakov.dto.CourseDto;
import buzmakov.dto.LessonDto;
import buzmakov.exception.ResourceNotFoundException;
import buzmakov.mapper.CourseMapper;
import buzmakov.mapper.LessonMapper;
import buzmakov.model.Course;
import buzmakov.model.Lesson;
import buzmakov.repository.CourseRepository;
import buzmakov.repository.LessonRepository;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.val;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

// Сервис для работы с курсами.
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class CourseService {

    CourseRepository courseRepository;
    LessonRepository lessonRepository;
    CourseMapper courseMapper;
    LessonMapper lessonMapper;

    public List<CourseDto> getAll() {
        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toDto)
                .toList();
    }

    public CourseDto getById(final Integer id) {
        val course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с id %s не найден.".formatted(id)));
        return courseMapper.toDto(course);
    }

    public CourseDto getByTitle(final String title) {
        val course = courseRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с названием %s не найден.".formatted(title)));
        return courseMapper.toDto(course);
    }

    @Transactional
    public CourseDto create(final CourseDto dto) {
        if (courseRepository.existsByTitle(dto.title())) {
            throw new IllegalArgumentException(
                    "Курс с названием %s уже существует.".formatted(dto.title()));
        }
        val course = courseMapper.toEntity(dto);
        val saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }

    @Transactional
    public CourseDto updateById(final Integer id, final CourseDto dto) {
        val course = courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с id %s не найден.".formatted(id)));
        return updateCourse(dto, course);
    }

    @Transactional
    public CourseDto updateByTitle(final String title, final CourseDto dto) {
        val course = courseRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с названием %s не найден.".formatted(title)));
        return updateCourse(dto, course);
    }

    @Transactional
    public void deleteById(final Integer id) {
        if (!courseRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Курс с id %s не найден.".formatted(id));
        }
        courseRepository.deleteById(id);
    }

    @Transactional
    public void deleteByTitle(final String title) {
        val course = courseRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с названием %s не найден.".formatted(title)));
        courseRepository.delete(course);
    }

    public List<LessonDto> getLessons(final Integer courseId) {
        if (!courseRepository.existsById(courseId)) {
            throw new ResourceNotFoundException(
                    "Курс с id %s не найден.".formatted(courseId));
        }
        return lessonRepository.findByCourseId(courseId)
                .stream()
                .map(lessonMapper::toDto)
                .toList();
    }

    private CourseDto updateCourse(final CourseDto dto, final Course course) {
        course.setTitle(dto.title());
        course.setDescription(dto.description());
        val saved = courseRepository.save(course);
        return courseMapper.toDto(saved);
    }
}
