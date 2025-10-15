package narxoz.midterm.controller;

import lombok.RequiredArgsConstructor;
import narxoz.midterm.dto.StudentDto;
import narxoz.midterm.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/student")
public class StudentApi {

    private final StudentService studentService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id){
        return new ResponseEntity<>(studentService.getById(id), HttpStatus.OK);
    }
    @GetMapping("/all")
    public ResponseEntity<?> getAll() {
        return new ResponseEntity<>(studentService.getAll(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody StudentDto studentDto){
        studentService.createStudent(studentDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
