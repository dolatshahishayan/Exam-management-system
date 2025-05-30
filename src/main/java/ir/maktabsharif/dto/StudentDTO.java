package ir.maktabsharif.dto;

import lombok.*;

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
