package ru.itis.demo.services;

import org.springframework.stereotype.Service;
import ru.itis.demo.models.CollaboratorTask;
import ru.itis.demo.models.Task;
import ru.itis.demo.repositories.CollaboratorTaskRepository;

import java.util.List;

@Service
public class CollaboratorTaskService {

    CollaboratorTaskRepository collaboratorTaskRepository;

    public CollaboratorTaskService(CollaboratorTaskRepository collaboratorTaskRepository) {
        this.collaboratorTaskRepository = collaboratorTaskRepository;
    }

    public List<Long> findIdByCollaboratorId(Long collaboratorId) {
     return collaboratorTaskRepository.findIdByCollaboratorId(collaboratorId);
    }

    public void Save(CollaboratorTask collaboratorTask) {
        collaboratorTaskRepository.save(collaboratorTask);
    }

    public CollaboratorTask findByCollaboratorIdAndTaskId(Long collaboratorId, Long taskId) {
        return collaboratorTaskRepository.findByCollaboratorIdAndTaskId(collaboratorId, taskId);
    }

    public List<Long> findTaskIdByCollaboratorId(Long collaboratorId) {
        return collaboratorTaskRepository.findTaskIdByCollaboratorId(collaboratorId);
    }
}
