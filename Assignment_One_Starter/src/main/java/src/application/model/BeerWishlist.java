package src.application.model;

import jakarta.persistence.*;
import lombok.*;
import java.io.Serializable;
import java.util.Date;

@Entity
@Table(name = "Wishlist", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "beer_id"}))
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BeerWishlist implements Serializable{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long wishlist_id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    @ToString.Exclude
    private User user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "beer_id", nullable = false)
    @ToString.Exclude
    private Beer beer;

    @Temporal(TemporalType.TIMESTAMP)
    private Date addedDate = new Date();
}





