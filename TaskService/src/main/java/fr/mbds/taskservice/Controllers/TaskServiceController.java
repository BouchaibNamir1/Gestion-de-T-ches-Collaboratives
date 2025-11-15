package fr.mbds.taskservice.Controllers;

import fr.mbds.taskservice.DTO.TaskDTO;
import fr.mbds.taskservice.DTO.TaskResponseDTO;
import fr.mbds.taskservice.DTO.UserResponseDTO;
import fr.mbds.taskservice.Services.TaskServiceManager;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskServiceController {

    private final TaskServiceManager taskServiceManager;


    // GET /api/tasks
    @GetMapping
    public List<TaskResponseDTO> getAllTasks() {
        return taskServiceManager.getAllTasks();
    }

    // POST /api/tasks
    @PostMapping
    public TaskResponseDTO createTask(@RequestBody TaskDTO taskDTO) {
        return taskServiceManager.createTask(taskDTO);
    }

    // GET /api/tasks/{id}
    @GetMapping("/{id}")
    public TaskResponseDTO getTaskById(@PathVariable Long id) {
        return taskServiceManager.getTaskById(id);
    }

    // DELETE /api/tasks/{id}
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskServiceManager.deleteTask(id);
    }

    @GetMapping("/{id}/users")
    public List<UserResponseDTO> getUsersForTask(@PathVariable Long id) {
        return taskServiceManager.getUsersForTask(id);
    }
}
