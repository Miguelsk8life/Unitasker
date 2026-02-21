package ru.itis.demo.services;
import org.springframework.stereotype.Service;
import ru.itis.demo.models.Collaborator;
import ru.itis.demo.models.Project;
import ru.itis.demo.models.User;
import ru.itis.demo.repositories.CollaboratorRepository;

import java.util.List;

@Service
public class CollaboratorService {
    private final CollaboratorRepository collaboratorRepository;

    public CollaboratorService(CollaboratorRepository collaboratorRepository) {
        this.collaboratorRepository = collaboratorRepository;
    }

    public Collaborator findByUserIdAndProjectId(Long userId , Long projectId) {
       return collaboratorRepository.findByUserIdAndProjectId(userId , projectId);
    }

    public List<Collaborator> findByUserId(Long userId) {
        return collaboratorRepository.findByUserId(userId);
    }

    public void save(Collaborator collaborator) {
        collaboratorRepository.save(collaborator);
    }

    public Collaborator findByUserAndProject(User user, Project project) {
        return collaboratorRepository.findByUserAndProject(user, project);
    }

    public List<Long> findUserIdByProjectId(Long projectId) {
        return collaboratorRepository.findUserIdByProjectId(projectId);
    }

}
