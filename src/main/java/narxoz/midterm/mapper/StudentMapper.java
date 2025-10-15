package narxoz.midterm.mapper;
import narxoz.midterm.dto.StudentDto;
import narxoz.midterm.entity.StudentEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")

public interface StudentMapper {
    @Mapping(target = "firstNameDto", source = "firstNameEntity")
    @Mapping(target = "courseId", source = "course.id")
    StudentDto toDto(StudentEntity studentEntity);
    @Mapping(target = "course", ignore = true)
    StudentEntity toEntity(StudentDto studentDto);
    List<StudentDto> toDtoList(List<StudentEntity> studentEntityList);
}
