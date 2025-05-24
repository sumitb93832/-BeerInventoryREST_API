package src.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import src.application.model.Beer;
import src.application.model.Review;
import src.application.model.User;

import java.util.List;
import java.util.Optional;
@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    @Query("SELECT r FROM Review r WHERE r.user.user_id = :user_id AND r.beer.id = :beer_id")
    Optional<Review> findByUserIdAndBeerId(@Param("user_id") Long user_id, @Param("beer_id") Long beer_id);

    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.beer.id = :beer_id")
    Double calculateAverageRating(@Param("beer_id") Long beer_id);

}
