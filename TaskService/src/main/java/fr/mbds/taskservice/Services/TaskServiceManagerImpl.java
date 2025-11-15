package fr.mbds.taskservice.Services;


import fr.mbds.taskservice.DTO.TaskDTO;
import fr.mbds.taskservice.DTO.TaskResponseDTO;
import fr.mbds.taskservice.DTO.UserResponseDTO;
import fr.mbds.taskservice.Entities.TaskService;
import fr.mbds.taskservice.Feign.UserServiceClient;
import fr.mbds.taskservice.Mappers.TaskMapper;
import fr.mbds.taskservice.Repository.TaskServiceRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TaskServiceManagerImpl implements TaskServiceManager {

    private final TaskServiceRepository taskServiceRepository;

    private final UserServiceClient userServiceClient;

    @Override
    public TaskResponseDTO createTask(TaskDTO taskDTO) {
        TaskService entity = TaskMapper.toEntity(taskDTO);
        TaskService saved = taskServiceRepository.save(entity);
        return TaskMapper.toResponseDTO(saved);
    }

    @Override
    public List<TaskResponseDTO> getAllTasks() {
        List<TaskService> tasks = taskServiceRepository.findAll();
        return TaskMapper.toResponseDTOList(tasks);
    }

    @Override
    public TaskResponseDTO getTaskById(Long id) {
        return taskServiceRepository.findById(id)
                .map(TaskMapper::toResponseDTO)
                .orElse(null);
    }

    @Override
    public void deleteTask(Long id) {
        taskServiceRepository.deleteById(id);
    }

    @Override
    @CircuitBreaker(name = "userService", fallbackMethod = "getUsersForTaskFallback")
    public List<UserResponseDTO> getUsersForTask(Long taskId) {
        TaskService task = taskServiceRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        // Pour chaque id utilisateur de la tâche, on appelle le UserService via Feign
        return task.getUtilisateursAttribues().stream()
                .map(userServiceClient::getUserById)
                .collect(Collectors.toList());
    }

    private List<UserResponseDTO> getUsersForTaskFallback(Long taskId, Throwable ex) {
        // Tu peux logguer l'erreur si tu veux
        System.out.println("Fallback getUsersForTask pour taskId=" + taskId + " cause=" + ex.getMessage());

        // Stratégie simple : on renvoie une liste vide
        return List.of();
    }
}
