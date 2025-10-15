package narxoz.midterm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class StudentDto {
    private Long id;
    private String firstNameDto;
    private String lastNameDto;
    private int age;
    private String email;
    private Long courseId;
    private String courseName;
}
