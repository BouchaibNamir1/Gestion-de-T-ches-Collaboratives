package fr.mbds.taskservice.DTO;

import fr.mbds.taskservice.enums.TaskStatus;
import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskDTO {
    private String titre;
    private String description;
    private TaskStatus statut;              // OUVERT, EN_COURS, TERMINEE
    private List<Long> utilisateursAttribues;
}
