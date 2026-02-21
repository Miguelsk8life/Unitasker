package ru.itis.demo.dto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ProjectForm {
    private String projectName;
    private String description;
    private String subject;
    //private User user;
    //private final boolean isActive = true;
}
