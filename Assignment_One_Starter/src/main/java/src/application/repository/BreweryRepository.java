package src.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import src.application.model.Beer;
import src.application.model.Brewery;
import src.application.model.User;

import java.util.Optional;

@Repository
public interface BreweryRepository extends JpaRepository<Brewery, Long> {
    Optional<Brewery> findByName(@Param("name") String name);
}
