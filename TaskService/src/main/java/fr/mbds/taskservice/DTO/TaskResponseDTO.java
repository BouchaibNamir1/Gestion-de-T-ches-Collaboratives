package fr.mbds.taskservice.DTO;

import fr.mbds.taskservice.enums.TaskStatus;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponseDTO {
    private Long id;
    private String titre;
    private String description;
    private TaskStatus statut;
    private List<Long> utilisateursAttribues;
}
