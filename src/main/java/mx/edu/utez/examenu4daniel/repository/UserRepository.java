package mx.edu.utez.examenu4daniel.repository;

import mx.edu.utez.examenu4daniel.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Integer> {
}
