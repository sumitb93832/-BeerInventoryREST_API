package src.application.controllers;



import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import src.application.DTO.BeerWishListDTO;
import src.application.model.BeerWishlist;
import src.application.repository.BeerWishlistRepository;
import src.application.service.BeerWishListService;
import java.util.List;
import java.util.Map;

@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/beerWishlist")
public class BeerWishlistController {

    private final BeerWishListService beerWishListService;

    private final BeerWishlistRepository beerWishlistRepository;

    public BeerWishlistController(BeerWishListService beerWishListService, BeerWishlistRepository beerWishlistRepository) {
        this.beerWishListService = beerWishListService;
        this.beerWishlistRepository = beerWishlistRepository;
    }

    @PostMapping("/add")
    public ResponseEntity<?> addingToWishList(@RequestBody BeerWishListDTO request) {
        Long user_id = request.getUser_id();
        Long beer_id = request.getBeer_id();

        beerWishListService.addingToWishList(user_id, beer_id);
        return ResponseEntity.ok("Beer added to wishlist successfully!");
    }



    @DeleteMapping("/remove")
    public ResponseEntity<?> removeItems(@RequestParam Long user_id, @RequestParam Long beer_id) {
        beerWishListService.removeItems(user_id, beer_id);
        return ResponseEntity.ok("Beer removed from wishlist successfully.");
    }

    @GetMapping
    public ResponseEntity<?> getWishlistForUser(@RequestParam Long user_id) {
        List<BeerWishlist> wishlist = beerWishListService.getWishlistForUser(user_id);
        return ResponseEntity.ok(wishlist);
    }
}
