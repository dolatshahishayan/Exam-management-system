package ir.maktabsharif.model;

import ir.maktabsharif.base.model.BaseEntity;
import ir.maktabsharif.model.enums.Role;
import jakarta.persistence.Entity;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.JOINED)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class User extends BaseEntity {
    private String firstName;
    private String lastName;
    private Role role;
    private boolean isApproved;
}
