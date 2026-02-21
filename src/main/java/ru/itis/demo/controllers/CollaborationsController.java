package ru.itis.demo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.demo.dto.ProjectDto;
import ru.itis.demo.dto.TaskDto;
import ru.itis.demo.dto.UserDto;
import ru.itis.demo.models.Collaborator;
import ru.itis.demo.models.Project;
import ru.itis.demo.models.Task;
import ru.itis.demo.models.User;
import ru.itis.demo.services.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Controller
public class CollaborationsController {
    private final ProjectService projectService;

    private final CollaboratorService collaboratorService;

    private final CollaboratorTaskService collaboratorTaskService;

    private final TaskService taskService;

    private final UserService userService;

    public CollaborationsController(ProjectService projectService, CollaboratorService collaboratorService, CollaboratorTaskService collaboratorTaskService, TaskService taskService, UserService userService) {
        this.projectService = projectService;
        this.collaboratorService = collaboratorService;
        this.collaboratorTaskService = collaboratorTaskService;
        this.taskService = taskService;
        this.userService = userService;
    }



    @GetMapping("/showMyCollaborationTasks")
    public String showMyCollaborationTasks(Model model , Principal principal, HttpServletRequest request , @RequestParam("projectId") Long projectId) {
     String themePage = ThemeController.getThemePage(request,  principal);
     User user = userService.findUserByUsername(principal.getName()).orElse(null);
     Collaborator collaborator = collaboratorService.findByUserIdAndProjectId(Objects.requireNonNull(user).getId(), projectId);
     List<Long> taskIdList = collaboratorTaskService.findTaskIdByCollaboratorId(collaborator.getId());
     List<TaskDto> taskFormList = new ArrayList<>();
     for(Long id : taskIdList) {
         Task task = taskService.findById(id);
         taskFormList.add(
                 TaskDto.builder()
                         .name(task.getTaskName())
                         .description(task.getDescription())
                         .id(task.getId())
                         .build()
         );
     }
     model.addAttribute("themePage", themePage);
     model.addAttribute("tasks", taskFormList);
     return "collaborations/my_collaborationsTasks_page";
    }


    @GetMapping("/showMyCollaborations")
    public String showMyCollaborationProjects(Principal principal, Model model, HttpServletRequest request) {
        String themePage = ThemeController.getThemePage(request, principal);
        User user = userService.findUserByUsername(principal.getName()).orElse(null);
        List<Collaborator> collaboratorList = collaboratorService.findByUserId(user != null ? user.getId() : null);
        List<Project> projectList = new ArrayList<>();
        List<User> userList = new ArrayList<>();

        for(Collaborator collaborator : collaboratorList) {
            projectList.add(projectService.findById(collaborator.getProject().getId()).orElse(null));
            userList.add(userService.findById(collaborator.getUser().getId()).orElse(null));
        }

        List<ProjectDto> projectDtoList = new ArrayList<>();
        List<UserDto> userDtoList = new ArrayList<>();

        for(User users : userList){
            userDtoList.add(
                    UserDto.builder()
                            .username(users.getUsername())
                            .email(users.getEmail())
                            .id(users.getId())
                            .build()
            );
        }

        for(Project project : projectList){
            projectDtoList.add(
                    ProjectDto.builder()
                            .name(project.getProjectName())
                            .subject(project.getSubject())
                            .description(project.getDescription())
                            .id(project.getId())
                            .build()
            );
        }

        model.addAttribute("themePage", themePage);
        model.addAttribute("users" , userDtoList);
        model.addAttribute("projects" , projectDtoList);
        return "collaborations/my_collaborations_page";

    }
}
