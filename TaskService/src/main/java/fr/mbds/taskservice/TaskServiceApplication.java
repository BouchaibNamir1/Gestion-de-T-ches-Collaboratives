package fr.mbds.taskservice;

import fr.mbds.taskservice.Entities.TaskService;
import fr.mbds.taskservice.Repository.TaskServiceRepository;
import fr.mbds.taskservice.enums.TaskStatus;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.cloud.openfeign.EnableFeignClients;

import java.util.List;

@SpringBootApplication
@EnableFeignClients
public class TaskServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(TaskServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner(TaskServiceRepository taskRepository) {
		return args -> {

			List<TaskService> tasks = List.of(
					TaskService.builder()
							.titre("Configurer projet Spring Boot")
							.description("Créer la structure du projet TaskService")
							.statut(TaskStatus.OUVERTE)
							.utilisateursAttribues(List.of(1L, 2L))
							.build(),

					TaskService.builder()
							.titre("Développer API REST")
							.description("Implémenter les endpoints CRUD")
							.statut(TaskStatus.EN_COURS)
							.utilisateursAttribues(List.of(3L))
							.build(),

					TaskService.builder()
							.titre("Rédiger documentation")
							.description("Rédiger README + description des microservices")
							.statut(TaskStatus.TERMINEE)
							.utilisateursAttribues(List.of(2L))
							.build()
			);

			taskRepository.saveAll(tasks);
		};
	}
}
