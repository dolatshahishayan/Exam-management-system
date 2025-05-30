package ir.maktabsharif.dto;

import ir.maktabsharif.model.Course;
import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TeacherUpdateDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private Role role;
    private Status status;
    private List<CourseDTO> course;
}
