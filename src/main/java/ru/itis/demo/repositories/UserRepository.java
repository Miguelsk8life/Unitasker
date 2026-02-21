package ru.itis.demo.repositories;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.itis.demo.dto.UserDto;
import ru.itis.demo.models.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    Optional<User> findByUsername(String username);
    @NotNull Optional<User> findById(@NotNull Long id);
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);



    @Query("SELECT u.username FROM User u WHERE u.isVerified = true")
    List<String>findAllUsernamesByIsVerifiedTrue();

  /*User createUser(User user);
    User updateUser(User user);
    void deleteUserById(Long id);*/
}
