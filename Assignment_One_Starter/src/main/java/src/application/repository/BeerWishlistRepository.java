package src.application.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import src.application.model.BeerWishlist;
import src.application.model.User;
import src.application.model.Beer;
import java.util.List;
import java.util.Optional;
@Repository
public interface BeerWishlistRepository extends JpaRepository<BeerWishlist, Long> {
    @Query("SELECT b FROM BeerWishlist b WHERE b.user.user_id = :user_id " +
            "AND b.beer.id = :beer_id ")
    Optional<BeerWishlist> findByUserAndBeer(@Param("user_id") Long user_id,
                                                    @Param("beer_id") Long beer_id);

    @Query("SELECT b FROM BeerWishlist b WHERE b.user.user_id = :user_id ")
    List<BeerWishlist> findByUser(@Param("user_id") Long user_id);

    @Modifying
    @Query("DELETE FROM BeerWishlist b " +
            "WHERE b.user.user_id = :user_id " +
            "  AND b.beer.id = :beer_id ")
    void deleteByUserAndBeer(@Param("user_id") Long user_id,
                                    @Param("beer_id") Long beer_id);
}


