package narxoz.midterm.controller;

import lombok.RequiredArgsConstructor;
import narxoz.midterm.dto.CourseDto;
import narxoz.midterm.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/course")
public class CourseApi {

    private final CourseService courseService;

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable("id") Long id){
        return new ResponseEntity<>(courseService.getById(id), HttpStatus.OK);
    }
    @GetMapping("/all")
    public ResponseEntity<?> getAll(){
        return new ResponseEntity<>(courseService.getAll(), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<?> create(@RequestBody CourseDto courseDto){
        courseService.createCourse(courseDto);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
