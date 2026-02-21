package ru.itis.demo.services;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import ru.itis.demo.exceptions.CustomException;
import ru.itis.demo.models.Task;
import ru.itis.demo.repositories.TaskRepository;

import java.util.List;

@Service
public class TaskService {
    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    public List<Task> findAllById(Long id) {
        return taskRepository.findTasksById(id);
    }

    public Task findById(Long id) {
        return taskRepository.findTaskById(id);
    }

    public void save(Task task) {
        if(taskRepository.existsTaskById(task.getId())) {
            throw new CustomException("This task name : " + task.getTaskName()  + " already exists, please write another one" , HttpStatus.BAD_REQUEST);
        }
        taskRepository.save(task);
    }

    public List<Task> findAllByProjectId(Long projectId) {
        return taskRepository.findAllByProjectId(projectId);
    }
}
