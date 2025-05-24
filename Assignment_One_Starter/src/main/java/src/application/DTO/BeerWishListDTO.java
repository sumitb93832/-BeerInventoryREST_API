package src.application.DTO;


import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BeerWishListDTO {

    private Long user_id;
    private Long beer_id;
}
