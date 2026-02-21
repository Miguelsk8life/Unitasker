package ru.itis.demo.dto;
import lombok.*;


@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserForm {
    private String username;
    private String name;
    private String lastname;
    private String password;
    private String email;
    private String repeatPassword;
}
