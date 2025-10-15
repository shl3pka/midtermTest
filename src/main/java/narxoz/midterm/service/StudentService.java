package narxoz.midterm.service;

import lombok.RequiredArgsConstructor;
import narxoz.midterm.dto.StudentDto;
import narxoz.midterm.entity.CourseEntity;
import narxoz.midterm.entity.StudentEntity;
import narxoz.midterm.mapper.StudentMapper;
import narxoz.midterm.repository.CourseRepository;
import narxoz.midterm.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final CourseRepository courseRepository;

    public StudentDto getById(Long id){
        return studentMapper.toDto(studentRepository.findById(id).orElseThrow());
    }

    public void createStudent(StudentDto studentDto) {
        StudentEntity studentEntity = studentMapper.toEntity(studentDto);

        if (studentDto.getCourseId() != null) {
            CourseEntity course = courseRepository.findById(studentDto.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found"));
            studentEntity.setCourse(course);
        }

        studentRepository.save(studentEntity);
    }

    public List<StudentDto> getAll(){
        return studentMapper.toDtoList(studentRepository.findAll());
    }


}
