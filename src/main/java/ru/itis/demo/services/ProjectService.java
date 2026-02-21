package ru.itis.demo.services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.itis.demo.exceptions.CustomException;
import ru.itis.demo.models.Project;
import ru.itis.demo.models.User;
import ru.itis.demo.repositories.ProjectRepository;
import java.util.List;
import java.util.Optional;


@Service
public class ProjectService {
    ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
    this.projectRepository = projectRepository;
}

   public Long getProjectIdByUser(User user) {
     return projectRepository.getIdByUser(user);
   }

   public Project findByProjectName(String projectName) {
        return projectRepository.findByProjectName(projectName);
   }

   public List<Project> findAllProjectsBySubject(String subject) {
        return projectRepository.findAllBySubject(subject);
   }

   public Optional<Project> findById(Long id) {
        return projectRepository.findById(id);
   }

   public void save(Project project) {
        if(projectRepository.existsById(project.getId())) {
            throw new CustomException("this project : " + project.getProjectName() + " already exists, please write another one" , HttpStatus.BAD_REQUEST);
        }
        projectRepository.save(project);
   }

   public List<Project> findAllProjectsByUser(User user) {
      return projectRepository.findAllByUser(user);
   }

   public Long findUserIdById(Long id) {
        return projectRepository.findUserIdById(id);
   }
}
