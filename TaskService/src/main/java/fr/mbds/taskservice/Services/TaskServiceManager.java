package fr.mbds.taskservice.Services;

import fr.mbds.taskservice.DTO.TaskDTO;
import fr.mbds.taskservice.DTO.TaskResponseDTO;

import java.util.List;

public interface TaskServiceManager {

    TaskResponseDTO createTask(TaskDTO taskDTO);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO getTaskById(Long id);

    void deleteTask(Long id);
}
