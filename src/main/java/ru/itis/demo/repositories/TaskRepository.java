package ru.itis.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.itis.demo.models.Task;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findTasksById(Long id);
    Task findTaskById(Long id);
    List<Task>findAllByProjectId(Long id);
    boolean existsTaskById(Long id);
}
