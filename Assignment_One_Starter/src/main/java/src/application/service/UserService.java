package src.application.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import src.application.DTO.BreweryDTO;
import src.application.DTO.ReviewDTO;
import src.application.DTO.UserDTO;
import src.application.model.Beer;
import src.application.model.Review;
import src.application.model.Role;
import src.application.model.User;
import src.application.repository.UserRepository;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class UserService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    public List<UserDTO> getAllUsersDetails() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(this::UserDTO)
                .collect(Collectors.toList());
    }

    private UserDTO UserDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.setFullName(user.getFirstName() + " " + user.getLastName());
        userDTO.setEmail(user.getEmail());

        List<ReviewDTO> reviewDTOs = user.getReviews().stream()
                .map(this::ReviewDTO)
                .collect(Collectors.toList());

        userDTO.setReviews(reviewDTOs);

        return userDTO;
    }

    private ReviewDTO ReviewDTO(Review review) {
        ReviewDTO reviewDTO = new ReviewDTO();
        Beer beer = review.getBeer();

        reviewDTO.setBeerName(beer.getName());
        reviewDTO.setAbv(beer.getAbv());

        if (beer.getStyle() != null) {
            reviewDTO.setStyle_name(beer.getStyle().getStyle_name());
        }

        if (beer.getCategory() != null) {
            reviewDTO.setCategory(beer.getCategory().getCat_name());
        }

        if (beer.getBrewery() != null) {
            BreweryDTO breweryDTO = new BreweryDTO();
            breweryDTO.setName(beer.getBrewery().getName());
            breweryDTO.setCountry(beer.getBrewery().getCountry());
            breweryDTO.setState(beer.getBrewery().getState());
            reviewDTO.setBrewery(breweryDTO);
        }

        reviewDTO.setRating(review.getRating());
        reviewDTO.setComment(review.getComment());
        reviewDTO.setReviewDate(review.getReviewDate());

        return reviewDTO;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found : " + email));

        List<GrantedAuthority> authorities = List.of(
                new SimpleGrantedAuthority("ROLE_" + user.getRole().name())
        );

        //Log the authorities to the console to verify they are being assigned
        System.out.println("Granted Authorities: " + authorities);

        //Create and return a new instance of User, this is a class provided by Spring
        //Security that implements the UserDetails interface
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(), //the username in our app
                user.getPassword(), //the hashed pwd
                //four boolean values for user account status to indicate whether the account is
                true, //enabled
                true, //not expired
                true, //credentials are not expired
                true, //account it not locked
                authorities
        );
    }



}
