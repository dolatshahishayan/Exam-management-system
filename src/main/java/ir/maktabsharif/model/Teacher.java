package ir.maktabsharif.model;

import ir.maktabsharif.model.enums.Role;
import ir.maktabsharif.model.enums.Status;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Teacher extends User{
    @OneToMany(mappedBy = "teacher")
    private List<Course> courses;
    public Teacher(String firstName, String lastName,String username,String password, Role role) {
        super(firstName, lastName,username,password, role);
    }

    public Teacher(String firstName, String lastName,String username,String password, Role role, Status status, List<Course> courses) {
        super(firstName, lastName,username,password, role, status);
        this.courses = courses;
    }
    public Teacher(Integer id,String firstName, String lastName){
        this.setId(id);
        this.setFirstName(firstName);
        this.setLastName(lastName);
    }
}
