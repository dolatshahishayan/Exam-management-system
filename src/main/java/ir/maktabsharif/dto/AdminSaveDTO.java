package ir.maktabsharif.dto;

import ir.maktabsharif.model.enums.Role;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AdminSaveDTO {
    private String firstName;
    private String lastName;
    private Role role;
    private boolean isApproved;
}
