package fr.mbds.taskservice.Feign;

import fr.mbds.taskservice.DTO.UserResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(
        name = "UserService",
        url = "http://localhost:8080/api/users"   // UserService tourne sur 8080
)
public interface UserServiceClient {

    @GetMapping
    List<UserResponseDTO> getAllUsers();

    @GetMapping("/{id}")
    UserResponseDTO getUserById(@PathVariable("id") Long id);
}
