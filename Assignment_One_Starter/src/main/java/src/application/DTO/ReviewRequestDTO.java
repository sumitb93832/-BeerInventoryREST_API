package src.application.DTO;



import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewRequestDTO {
    private Long user_id;
    private Long beer_id;
    private int rating;
    private String comment;
}