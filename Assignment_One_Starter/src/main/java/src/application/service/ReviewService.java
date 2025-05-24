package src.application.service;


import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import src.application.model.Beer;
import src.application.model.Review;
import src.application.model.User;
import src.application.repository.BeerRepository;
import src.application.repository.ReviewRepository;
import src.application.repository.UserRepository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final BeerRepository beerRepository;

    public ReviewService(ReviewRepository reviewRepository, UserRepository userRepository, BeerRepository beerRepository) {
        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.beerRepository = beerRepository;
    }

    @Transactional
    public Review submitReview(Long user_id, Long beer_id, int rating, String comment) {
        // Fetch user and beer
        Optional<User> userOptional = userRepository.findById(user_id);
        Optional<Beer> beerOptional = beerRepository.findById(beer_id);

        if (userOptional.isEmpty() || beerOptional.isEmpty()) {
            throw new IllegalArgumentException("User or Beer not found");
        }

        User user = userOptional.get();
        Beer beer = beerOptional.get();

        Optional<Review> existingReview = reviewRepository.findByUserIdAndBeerId(user_id, beer_id);
        if (existingReview.isPresent()) {
            throw new IllegalStateException("Review already exists for this user.");
        }

        Review review = new Review();
        review.setUser(user);
        review.setBeer(beer);
        review.setRating(rating);
        review.setComment(comment);
        review.setReviewDate(new Date());

        reviewRepository.save(review);

        updateBeerRating(beer_id);

        return review;
    }

    @Transactional
    public Review updateReview(Long user_id, Long beer_id, int rating, String comment) {
        Optional<Review> reviewOptional = reviewRepository.findByUserIdAndBeerId(user_id, beer_id);

        if (reviewOptional.isEmpty()) {
            throw new IllegalArgumentException("Review does not exist.");
        }

        Review review = reviewOptional.get();
        review.setRating(rating);
        review.setComment(comment);
        review.setReviewDate(new Date());

        reviewRepository.save(review);

        updateBeerRating(beer_id);

        return review;


    }

    @Transactional
    public void updateBeerRating(Long beerId) {
        Double avg_rating = reviewRepository.calculateAverageRating(beerId);
        Optional<Beer> beerOptional = beerRepository.findById(beerId);
        if (beerOptional.isPresent() && avg_rating != null) {
            Beer beer = beerOptional.get();
            beer.setAvg_rating(avg_rating);
            beerRepository.save(beer);
        }
    }
}


