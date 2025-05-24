package src.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import src.application.model.Beer;
import src.application.model.User;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    //Custom query if needed
    Optional<User> findByEmail(String email);
    Optional<User> findById(@Param("user_id") Long user_id);
}
