package fr.mbds.userservice.Repository;

import fr.mbds.userservice.Entities.UserService;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserServiceRepository extends JpaRepository<UserService, Long> {

}
