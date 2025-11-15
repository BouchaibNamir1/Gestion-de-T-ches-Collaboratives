package fr.mbds.taskservice.Repository;

import fr.mbds.taskservice.Entities.TaskService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface TaskServiceRepository extends JpaRepository<TaskService, Long> {

}
