package buzmakov.service;

import buzmakov.dto.LessonDto;
import buzmakov.exception.ResourceNotFoundException;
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

// Сервис для работы с уроками.
@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class LessonService {

    LessonRepository lessonRepository;
    CourseRepository courseRepository;
    LessonMapper lessonMapper;

    public List<LessonDto> getAll() {
        return lessonRepository.findAll()
                .stream()
                .map(lessonMapper::toDto)
                .toList();
    }

    public LessonDto getById(final Integer id) {
        val lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Урок с id %s не найден.".formatted(id)));
        return lessonMapper.toDto(lesson);
    }

    public LessonDto getByTitle(final String title) {
        val lesson = lessonRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Урок с названием %s не найден.".formatted(title)));
        return lessonMapper.toDto(lesson);
    }

    @Transactional
    public LessonDto create(final LessonDto dto) {
        val course = courseRepository.findById(dto.courseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с id %s не найден.".formatted(dto.courseId())));
        val lesson = lessonMapper.toEntity(dto);
        lesson.setCourse(course);
        val saved = lessonRepository.save(lesson);
        return lessonMapper.toDto(saved);
    }

    @Transactional
    public LessonDto updateById(final Integer id, final LessonDto dto) {
        val lesson = lessonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Урок с id %s не найден.".formatted(id)));
        return updateLesson(dto, lesson);
    }

    @Transactional
    public LessonDto updateByTitle(final String title, final LessonDto dto) {
        val lesson = lessonRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Урок с названием %s не найден.".formatted(title)));
        return updateLesson(dto, lesson);
    }

    @Transactional
    public void deleteById(final Integer id) {
        if (!lessonRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Урок с id %s не найден.".formatted(id));
        }
        lessonRepository.deleteById(id);
    }

    @Transactional
    public void deleteByTitle(final String title) {
        val lesson = lessonRepository.findByTitle(title)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Урок с названием %s не найден.".formatted(title)));
        lessonRepository.delete(lesson);
    }

    private LessonDto updateLesson(final LessonDto dto, final Lesson lesson) {
        val course = courseRepository.findById(dto.courseId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Курс с id %s не найден.".formatted(dto.courseId())));
        lesson.setTitle(dto.title());
        lesson.setContent(dto.content());
        lesson.setCourse(course);
        val saved = lessonRepository.save(lesson);
        return lessonMapper.toDto(saved);
    }
}
