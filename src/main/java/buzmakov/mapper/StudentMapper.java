package buzmakov.mapper;

import buzmakov.dto.StudentDto;
import buzmakov.model.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring", uses = ProfileMapper.class)
public interface StudentMapper {

    StudentDto toDto(final Student student);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "profile", ignore = true)
    Student toEntity(final StudentDto dto);
}
