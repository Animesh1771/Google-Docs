package project.Google_Docs.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import project.Google_Docs.Entity.User;

import java.util.Optional;


// UserRepository
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
}
