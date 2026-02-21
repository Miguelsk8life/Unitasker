package ru.itis.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ru.itis.demo.models.CollaboratorTask;
import ru.itis.demo.models.Task;

import java.util.List;

public interface CollaboratorTaskRepository extends JpaRepository<CollaboratorTask, Long> {

 @Query("SELECT ct.id FROM CollaboratorTask ct WHERE ct.collaborator.id = :collaboratorId")
 List<Long> findIdByCollaboratorId(Long collaboratorId);

 CollaboratorTask findByCollaboratorIdAndTaskId(Long collaboratorId, Long taskId);

 @Query("SELECT c.task.id FROM CollaboratorTask c WHERE c.collaborator.id = :collaboratorId")
 List<Long> findTaskIdByCollaboratorId(Long collaboratorId);
}
