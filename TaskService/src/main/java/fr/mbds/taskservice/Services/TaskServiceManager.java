package fr.mbds.taskservice.Services;

import fr.mbds.taskservice.DTO.TaskDTO;
import fr.mbds.taskservice.DTO.TaskResponseDTO;
import fr.mbds.taskservice.DTO.UserResponseDTO;

import java.util.List;

public interface TaskServiceManager {

    TaskResponseDTO createTask(TaskDTO taskDTO);

    List<TaskResponseDTO> getAllTasks();

    TaskResponseDTO getTaskById(Long id);

    void deleteTask(Long id);

    List<UserResponseDTO> getUsersForTask(Long taskId);
}
