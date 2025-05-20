package ir.maktabsharif.dto;

import ir.maktabsharif.model.ExamResult;
import ir.maktabsharif.model.enums.Role;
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
    private Role role;
    private boolean isApproved;
    private List<ExamResult> examResults = new ArrayList<>();
}
