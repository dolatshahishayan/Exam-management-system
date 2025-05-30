package ir.maktabsharif.dto;

import ir.maktabsharif.model.Exam;
import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.StudentCourseEnrollment;
import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StudentUpdateDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private Role role;
    private Status status;
    private List<ExamResultDTO> examResults = new ArrayList<>();
    private List<StudentCourseEnrollmentDTO> studentCourseEnrollments;
    private Exam activeExam;
}
