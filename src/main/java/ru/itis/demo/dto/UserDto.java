package ru.itis.demo.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.itis.demo.models.User;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {
    private String email;
    private String password;
    private String username;
    private Long id;

    public UserDto from(User user) {
        return UserDto.builder().
                id(user.getId()).
                username(user.getUsername()).
                email(user.getEmail()).
                password(user.getPassword())
                .build();

    }
}
