package fr.mbds.taskservice.Services;


import fr.mbds.taskservice.DTO.TaskDTO;
import fr.mbds.taskservice.DTO.TaskResponseDTO;
import fr.mbds.taskservice.Entities.TaskService;
import fr.mbds.taskservice.Mappers.TaskMapper;
import fr.mbds.taskservice.Repository.TaskServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceManagerImpl implements TaskServiceManager {

    private final TaskServiceRepository taskServiceRepository;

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
}
