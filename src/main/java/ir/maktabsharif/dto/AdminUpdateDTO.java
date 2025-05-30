package ir.maktabsharif.dto;

import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AdminUpdateDTO {
    private Integer id;
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private Role role;
    private Status status;
}
