package ru.itis.demo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.itis.demo.dto.ProjectDto;
import ru.itis.demo.dto.ProjectForm;
import ru.itis.demo.dto.UserDto;
import ru.itis.demo.models.Project;
import ru.itis.demo.models.User;
import ru.itis.demo.services.ChatService;
import ru.itis.demo.services.CollaboratorService;
import ru.itis.demo.services.ProjectService;
import ru.itis.demo.services.UserService;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

@Controller
public class ProjectsController {
    ProjectService projectService;

    UserService userService;

    CollaboratorService collaboratorService;

    ChatService chatService;

    public ProjectsController(ProjectService projectService, UserService userService, CollaboratorService collaboratorService, ChatService chatService) {
        this.projectService = projectService;
        this.userService = userService;
        this.collaboratorService = collaboratorService;
        this.chatService = chatService;
    }

    @PostMapping("/createProject")
    public String createProject(Model model, HttpServletRequest request, Principal principal, @ModelAttribute ProjectForm projectForm, @RequestParam("number") int taskNumber) {
        String themePage = ThemeController.getThemePage(request, principal);
        User user = userService.findUserByUsername(principal.getName()).orElse(null);

        Long l = 12345678910L;
        Project project = Project.builder()
                .projectName(projectForm.getProjectName())
                .description(projectForm.getDescription())
                .subject(projectForm.getSubject())
                .isActive(true)
                .user(user)
                .id(l)
                .build();

        System.out.println("id" + project.getId());


        projectService.save(project);
        Long id = project.getId();
        System.out.println("id" + id);
        model.addAttribute("projectId", id);
        model.addAttribute("themePage", themePage);
        model.addAttribute("taskNumber", taskNumber);
        return "tasks/creation_tasks_page";
    }

    @PutMapping("/changeStatusProject")
    public String updateStatusProject(@RequestParam("eliminatedProject") String eliminatedProject) {
        projectService.findByProjectName(eliminatedProject).setActive(false);
        return "redirect:/creationProjects";
    }

    @GetMapping("/showProjectsBySubject")
    public String showAllProjects(Model model, @RequestParam("subject") String subject, HttpServletRequest request, Principal principal) {
        String themePage = ThemeController.getThemePage(request, principal);
        List<Project> allProjectsBySubject = new ArrayList<>(projectService.findAllProjectsBySubject(subject));
        List<Project> allProjectsBySubjectWithoutMyProjects = new ArrayList<>();
        for(Project project : allProjectsBySubject) {
            if(!project.getUser().getUsername().equals(principal.getName())) {
                allProjectsBySubjectWithoutMyProjects.add(project);
            }
        }
        model.addAttribute("subject" , subject);
        model.addAttribute("themePage", themePage);
        model.addAttribute("projects", allProjectsBySubjectWithoutMyProjects);
        return "projects/show_projects_page";
    }

    @GetMapping("/showInformationOwnProjects")
    public String showOwnProjectInformation(@RequestParam("projectId") Long projectId, Model model, HttpServletRequest request, Principal principal) {
        String themePage = ThemeController.getThemePage(request, principal);
        Project project = projectService.findById(projectId).orElse(null);
        ProjectDto projectDto = ProjectDto.builder()
                .name(project != null ? project.getProjectName() : null)
                .subject(project != null ? project.getSubject() : null)
                .description(project != null ? project.getDescription() : null)
                .id(project != null ? project.getId() : null)
                .build();

        List<Long> usersId = collaboratorService.findUserIdByProjectId(projectId);
        List<UserDto> userList = new ArrayList<>();

        for (Long collaboratorId : usersId) {
            User user = userService.findById(collaboratorId).orElse(null);
            userList.add(
                    UserDto.builder()
                            .username(user != null ? user.getUsername() : null)
                            .email(user != null ? user.getEmail() : null)
                            .id(user != null ? user.getId() : null)
                            .build()
            );
        }

        model.addAttribute("project", projectDto);
        model.addAttribute("themePage", themePage);
        model.addAttribute("users", userList);
        return "projects/information_own_projects_page";
    }

    @GetMapping("/projectInformationPage")
    public String ShowOwnProjects(Model model, HttpServletRequest request, Principal principal) {
        String themePage = ThemeController.getThemePage(request, principal);
        model.addAttribute("themePage", themePage);
        return "tasks/show_informationTasks_page";
    }


    @GetMapping("/creationProjectPage")
    public String getCreateProjectPage(Principal principal , HttpServletRequest request , Model model) {
        String themePage = ThemeController.getThemePage(request , principal );
        model.addAttribute("themePage", themePage);
        return "projects/creation_projects_page";
    }

    @GetMapping("/showOwnProjects")
    public String showOwnProjectsPage(Model model, HttpServletRequest request, Principal principal) {
        String themePage = ThemeController.getThemePage(request , principal);
        model.addAttribute("themePage", themePage);
        User user = userService.findUserByUsername(principal.getName()).orElse(null);
        List<Project> projectList = new ArrayList<>(projectService.findAllProjectsByUser(user));
        List<ProjectDto> projectDtoList = new ArrayList<>();
        for(Project project : projectList) {
            projectDtoList.add(
                    ProjectDto.builder()
                            .name(project.getProjectName())
                            .description(project.getDescription())
                            .subject(project.getDescription())
                            .id(project.getId())
                            .build()
            );
        }
        model.addAttribute("projects", projectDtoList);
        return "projects/show_own_projects_page";
    }



}
