package ru.itis.demo.repositories;

import org.jetbrains.annotations.NotNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.itis.demo.models.Project;
import ru.itis.demo.models.User;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Long getIdByUser(User user);
    Project findByProjectName(String projectName);
    List<Project> findAllBySubject(String subject);
    @NotNull Optional<Project> findById(@NotNull Long id);
    List<Project> findAllByUser(User user);
    @Query("SELECT p.user.id FROM Project p where p.id = :id")
    Long findUserIdById(Long id);
    boolean existsById(@NotNull Long id);
}
