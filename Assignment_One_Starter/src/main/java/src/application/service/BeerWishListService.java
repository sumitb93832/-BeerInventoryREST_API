package src.application.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import src.application.model.Beer;
import src.application.model.Brewery;
import src.application.model.User;
import src.application.model.BeerWishlist;
import src.application.repository.BeerRepository;
import src.application.repository.BreweryRepository;
import src.application.repository.UserRepository;
import src.application.repository.BeerWishlistRepository;
import java.util.List;
@Service
public class BeerWishListService {
    private final BeerWishlistRepository beerwishlistRepository;
    private final UserRepository userRepository;
    private final BeerRepository beerRepository;

    public BeerWishListService(BeerWishlistRepository beerwishlistRepository, UserRepository userRepository, BeerRepository beerRepository) {
        this.beerwishlistRepository = beerwishlistRepository;
        this.userRepository = userRepository;
        this.beerRepository = beerRepository;
    }

    @Transactional
    public BeerWishlist addingToWishList(Long user_id, Long beer_id) {
        User user = userRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Beer beer = beerRepository.findById(beer_id)
                .orElseThrow(() -> new RuntimeException("Beer not found"));

        if (beerwishlistRepository.findByUserAndBeer(user_id, beer_id).isPresent()) {
            throw new IllegalStateException("Beer already in wishlist for this user.");
        }

        BeerWishlist list = new BeerWishlist();
        list.setUser(user);
        list.setBeer(beer);
        return beerwishlistRepository.save(list);
    }

    @Transactional
    public void removeItems(Long user_id, Long beer_id) {
        userRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        beerRepository.findById(beer_id)
                .orElseThrow(() -> new RuntimeException("Beer not found"));
        beerwishlistRepository.deleteByUserAndBeer(user_id, beer_id);
    }

    public List<BeerWishlist> getWishlistForUser(Long user_id) {
       userRepository.findById(user_id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return beerwishlistRepository.findByUser(user_id);
    }
}



