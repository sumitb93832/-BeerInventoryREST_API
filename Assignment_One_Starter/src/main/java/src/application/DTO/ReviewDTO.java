package src.application.DTO;

import java.util.Date;

public class ReviewDTO {
    private String beerName;
    private String style_name;
    private Double abv;
    private String category;
    private BreweryDTO brewery;
    private Integer rating;
    private String comment;
    private Date reviewDate;


    public String getBeerName() {
        return beerName;
    }

    public void setBeerName(String beerName) {
        this.beerName = beerName;
    }

    public String getStyle_name() {
        return style_name;
    }

    public void setStyle_name(String style_name) {
        this.style_name = style_name;
    }

    public Double getAbv() {
        return abv;
    }

    public void setAbv(Double abv) {
        this.abv = abv;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public BreweryDTO getBrewery() {
        return brewery;
    }

    public void setBrewery(BreweryDTO brewery) {
        this.brewery = brewery;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }

    public void setComment(String comment) {
        this.comment = comment;
    }

    public Date getReviewDate() {
        return reviewDate;
    }

    public void setReviewDate(Date reviewDate) {
        this.reviewDate = reviewDate;
    }
}