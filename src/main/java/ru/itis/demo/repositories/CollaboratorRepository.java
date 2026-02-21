package ru.itis.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.itis.demo.models.Collaborator;
import ru.itis.demo.models.Project;
import ru.itis.demo.models.User;
import java.util.List;

public interface CollaboratorRepository extends JpaRepository<Collaborator, Long> {
    Collaborator findByUserIdAndProjectId(Long userId , Long projectId);
    List<Collaborator> findByUserId(Long userId);
    Collaborator findByUserAndProject(User user, Project project);
    @Query("SELECT c.user.id FROM Collaborator c WHERE c.project.id = :projectId")
    List<Long> findUserIdByProjectId(Long projectId);
}
