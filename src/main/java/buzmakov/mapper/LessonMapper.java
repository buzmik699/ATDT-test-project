package buzmakov.mapper;

import buzmakov.dto.LessonDto;
import buzmakov.model.Lesson;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface LessonMapper {

    LessonDto toDto(final Lesson lesson);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "course", ignore = true)
    Lesson toEntity(final LessonDto dto);
}
