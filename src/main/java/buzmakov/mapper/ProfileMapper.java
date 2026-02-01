package buzmakov.mapper;

import buzmakov.dto.ProfileDto;
import buzmakov.model.Profile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface ProfileMapper {

    ProfileDto toDto(final Profile profile);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", ignore = true)
    Profile toEntity(final ProfileDto dto);
}
