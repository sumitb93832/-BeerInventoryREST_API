package src.application.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import src.application.DTO.ReviewRequestDTO;
import src.application.model.Beer;
import src.application.model.Review;
import src.application.model.User;
import src.application.repository.BeerRepository;
import src.application.repository.UserRepository;
import src.application.service.ReviewService;

@PreAuthorize("hasRole('ADMIN')")
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;
    private final UserRepository userRepository;
    private final BeerRepository beerRepository;

    public ReviewController(ReviewService reviewService,
                            UserRepository userRepository,
                            BeerRepository beerRepository) {
        this.reviewService = reviewService;
        this.userRepository = userRepository;
        this.beerRepository = beerRepository;
    }

    @PostMapping("/submit")
    public ResponseEntity<String> submitReview(@RequestBody ReviewRequestDTO dto) {

        reviewService.submitReview(dto.getUser_id(), dto.getBeer_id(), dto.getRating(), dto.getComment());
        return ResponseEntity.ok("Review submitted successfully!");
    }

    @PutMapping("/update")
    public ResponseEntity<String> updateReview(@RequestBody ReviewRequestDTO dto) {

        reviewService.updateReview(dto.getUser_id(), dto.getBeer_id(), dto.getRating(), dto.getComment());
        return ResponseEntity.ok("Review updated successfully!");
    }
}






