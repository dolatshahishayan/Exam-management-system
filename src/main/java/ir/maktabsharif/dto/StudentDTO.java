package ir.maktabsharif.dto;

import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StudentDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
}
