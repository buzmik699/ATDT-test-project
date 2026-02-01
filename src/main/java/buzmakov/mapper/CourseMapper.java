package buzmakov.mapper;

import buzmakov.dto.CourseDto;
import buzmakov.model.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring", uses = LessonMapper.class)
public interface CourseMapper {

    CourseDto toDto(final Course course);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "lessons", ignore = true)
    Course toEntity(final CourseDto dto);
}
