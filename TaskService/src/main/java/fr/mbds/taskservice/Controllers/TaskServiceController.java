package fr.mbds.taskservice.Controllers;

import fr.mbds.taskservice.Entities.TaskService;
import fr.mbds.taskservice.Repository.TaskServiceRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskServiceController {

    private final TaskServiceRepository taskServiceRepository;

    public TaskServiceController(TaskServiceRepository taskServiceRepository) {
        this.taskServiceRepository = taskServiceRepository;
    }

    // GET /api/tasks
    @GetMapping
    public List<TaskService> getAllTasks() {
        return taskServiceRepository.findAll();
    }

    // POST /api/tasks
    @PostMapping
    public TaskService createTask(@RequestBody TaskService task) {
        return taskServiceRepository.save(task);
    }

    // GET /api/tasks/{id}
    @GetMapping("/{id}")
    public TaskService getTaskById(@PathVariable Long id) {
        return taskServiceRepository.findById(id).orElse(null);
    }

    // DELETE /api/tasks/{id}
    @DeleteMapping("/{id}")
    public void deleteTask(@PathVariable Long id) {
        taskServiceRepository.deleteById(id);
    }
}
