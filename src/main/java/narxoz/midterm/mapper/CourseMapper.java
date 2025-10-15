package narxoz.midterm.mapper;

import narxoz.midterm.dto.CourseDto;
import narxoz.midterm.entity.CourseEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "Spring")
public interface CourseMapper {
    @Mapping(target = "students", ignore = true)
    CourseDto toDto(CourseEntity courseEntity);
    CourseEntity toEntity(CourseDto courseDto);
    List<CourseDto> toDtoList(List<CourseEntity> courseEntityList);

}
