package ru.itis.demo.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import ru.itis.demo.models.Project;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TaskForm {
    private String taskName;
    private String description;
    //private Long projectId;
}
