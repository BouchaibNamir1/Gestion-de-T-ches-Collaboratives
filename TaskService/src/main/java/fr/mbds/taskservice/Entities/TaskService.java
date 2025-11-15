package fr.mbds.taskservice.Entities;

import fr.mbds.taskservice.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
public class TaskService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titre;

    private String description;

    @Enumerated(EnumType.STRING)
    private TaskStatus statut;   // OUVERT, EN_COURS, TERMINEE

    @ElementCollection
    private List<Long> utilisateursAttribues;
}
