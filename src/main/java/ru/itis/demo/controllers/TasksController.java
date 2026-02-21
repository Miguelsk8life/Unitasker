package ru.itis.demo.controllers;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.itis.demo.dto.ProjectTasksForm;
import ru.itis.demo.dto.TaskDto;
import ru.itis.demo.dto.TaskForm;
import ru.itis.demo.models.*;
import ru.itis.demo.services.*;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Controller
public class TasksController {
    private final TaskService taskService;
    private final ProjectService projectService;
    private final UserService userService;
    private final CollaboratorService collaboratorService;
    private final CollaboratorTaskService collaboratorTaskService;
    private final TelegramApiService telegramApiService;
    private final ChatService chatService;

    public TasksController(ProjectService projectService, TaskService taskService, UserService userService, CollaboratorService collaboratorService, CollaboratorTaskService collaboratorTaskService, TelegramApiService telegramApiService, ChatService chatService){
        this.projectService = projectService;
        this.taskService = taskService;
        this.userService = userService;
        this.collaboratorService = collaboratorService;
        this.collaboratorTaskService = collaboratorTaskService;
        this.telegramApiService = telegramApiService;
        this.chatService = chatService;
    }

    @GetMapping("/tasksInformation")
    public String showTaskInformation(@RequestParam("projectId") Long projectId, Model model, HttpServletRequest request, Principal principal) {
        String themePage = ThemeController.getThemePage(request, principal);
        Project project = projectService.findById(projectId).orElse(null);
        List<Task> taskList = new ArrayList<>(taskService.findAllByProjectId(projectId));
        List<TaskDto> taskDtoList = new ArrayList<>();
        for (Task task : taskList) {
            taskDtoList.add(
                    TaskDto.builder()
                            .name(task.getTaskName())
                            .description(task.getDescription())
                            .id(task.getId())
                            .build()
            );
        }
        model.addAttribute("projectId", projectId);
        model.addAttribute("themePage", themePage);
        model.addAttribute("tasks", taskDtoList);
        model.addAttribute("description", Objects.requireNonNull(project).getDescription());
        return "tasks/show_informationTasks_page";
    }

    @PostMapping("/JoiningProjectTask")
    public String joiningTaskProject(@RequestParam("projectId") Long projectId, @RequestParam("taskId") Long taskId, Model model, Principal principal, HttpServletRequest request) throws Exception{
        String color = ThemeController.getThemePage(request,  principal);
        model.addAttribute("color", color);
        Task task = taskService.findById(taskId);
        Project project = projectService.findById(projectId).orElse(null);
        Long userId = projectService.findUserIdById(Objects.requireNonNull(project).getId());
        User userOwn = userService.findById(userId).orElse(null);
        User user = userService.findUserByUsername(principal.getName()).orElse(null);
        Collaborator maybeCollaborator = collaboratorService.findByUserAndProject(user, project);
        if (maybeCollaborator == null) {
            Collaborator futureCollaborator = Collaborator.builder()
                    .user(user)
                    .project(project)
                    .build();

            CollaboratorTask collaboratorTask = CollaboratorTask.builder()
                    .task(task)
                    .collaborator(futureCollaborator)
                    .build();

            collaboratorService.save(futureCollaborator);
            sendMessageAndSaveTaskCollaborator(Objects.requireNonNull(userOwn) , task.getTaskName() , collaboratorTask , Objects.requireNonNull(project), Objects.requireNonNull(user));
            return "joining/after_joining_page";

        } else if (collaboratorTaskService.findByCollaboratorIdAndTaskId(maybeCollaborator.getId(), task.getId()) == null) {
            CollaboratorTask collaboratorTask = CollaboratorTask.builder()
                    .task(task)
                    .collaborator(maybeCollaborator)
                    .build();
            sendMessageAndSaveTaskCollaborator(Objects.requireNonNull(userOwn) , task.getTaskName() , collaboratorTask , Objects.requireNonNull(project), Objects.requireNonNull(user));
            return "joining/after_joining_page";
        } else {
            model.addAttribute("projectId" , projectId);
            return "joining/already_joined_page";
        }
    }

    @PostMapping("/creationTasks")
    public String createTasks(Model model, Principal principal, HttpServletRequest request, @ModelAttribute ProjectTasksForm projectTasksForm) {
        String color = ThemeController.getThemePage(request,  principal);
        model.addAttribute("color", color);
        for (TaskForm taskForm : projectTasksForm.getTasks()) {
            taskService.save(Task.builder()
                    .taskName(taskForm.getTaskName())
                    .description(taskForm.getDescription())
                    .project(
                            projectService.findById(projectTasksForm.getProjectId()).orElse(null)
                    )
                    .build());
        }
        return "redirect:/static/html/afterCreation_tasks.html";
    }

    @GetMapping("/collaboratedTasks")
    public String showCollaboratedTasks(Model model , Principal principal , HttpServletRequest request , @RequestParam("userId") Long userId, @RequestParam("projectId") Long projectId){
    String color = ThemeController.getThemePage(request, principal);
    model.addAttribute("color", color);
    Long collaboratorId = collaboratorService.findByUserIdAndProjectId(userId, projectId).getId();
    List<Long> taskIdList = collaboratorTaskService.findTaskIdByCollaboratorId(collaboratorId);
    List<Task> taskList = new ArrayList<>();
    List<TaskDto> taskDtoList = new ArrayList<>();
    for (Long taskId : taskIdList){
        taskList.add(
                taskService.findById(taskId)
        );
    }
    for(Task task : taskList){
        taskDtoList.add(
                TaskDto.builder()
                        .id(task.getId())
                        .name(task.getTaskName())
                        .description(task.getDescription())
                .build()
        );
    }
    model.addAttribute("tasks", taskDtoList);
    return "tasks/show_collaboratedTasks_page";
    }

    public void sendMessageAndSaveTaskCollaborator (User userOwn , String taskName , CollaboratorTask collaboratorTask , Project project, User user) throws Exception{
        collaboratorTaskService.Save(collaboratorTask);
        Chat chat = chatService.findByUserId(userOwn.getId());
        telegramApiService.sendMessage(String.valueOf(chat.getChatId()), "User : " + user.getUsername() + " has joined your project : " + project.getProjectName());
        telegramApiService.sendMessage(String.valueOf(chat.getChatId()) , "User : " + user.getUsername() + " has joined your task : " + taskName);
    }
}
