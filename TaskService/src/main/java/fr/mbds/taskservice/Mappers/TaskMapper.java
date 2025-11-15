package fr.mbds.taskservice.Mappers;

import fr.mbds.taskservice.DTO.TaskDTO;
import fr.mbds.taskservice.DTO.TaskResponseDTO;
import fr.mbds.taskservice.Entities.TaskService;

import java.util.List;
import java.util.stream.Collectors;

public class TaskMapper {

    public static TaskService toEntity(TaskDTO dto) {
        if (dto == null) return null;

        return TaskService.builder()
                .titre(dto.getTitre())
                .description(dto.getDescription())
                .statut(dto.getStatut())
                .utilisateursAttribues(dto.getUtilisateursAttribues())
                .build();
    }

    public static TaskResponseDTO toResponseDTO(TaskService entity) {
        if (entity == null) return null;

        return TaskResponseDTO.builder()
                .id(entity.getId())
                .titre(entity.getTitre())
                .description(entity.getDescription())
                .statut(entity.getStatut())
                .utilisateursAttribues(entity.getUtilisateursAttribues())
                .build();
    }

    public static List<TaskResponseDTO> toResponseDTOList(List<TaskService> entities) {
        return entities.stream()
                .map(TaskMapper::toResponseDTO)
                .collect(Collectors.toList());
    }
}
