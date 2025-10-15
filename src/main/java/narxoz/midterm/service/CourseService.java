package narxoz.midterm.service;

import lombok.RequiredArgsConstructor;
import narxoz.midterm.dto.CourseDto;
import narxoz.midterm.mapper.CourseMapper;
import narxoz.midterm.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseDto getById(Long id){
        return courseMapper.toDto(courseRepository.findById(id).orElseThrow());
    }
    public void createCourse(CourseDto courseDto){
        courseRepository.save(courseMapper.toEntity(courseDto));
    }
    public List<CourseDto> getAll() {
        return courseMapper.toDtoList(courseRepository.findAll());
    }
}
