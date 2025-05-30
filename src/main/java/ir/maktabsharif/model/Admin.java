package ir.maktabsharif.model;

import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
import jakarta.persistence.Entity;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@ToString
public class Admin extends User{
    public Admin(String firstName, String lastName,String username,String password, Role role) {
        super(firstName, lastName,username,password, role);
    }
}
