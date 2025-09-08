package com.user.service.Entity;
import com.user.service.Entity.HotelDTO;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Rating
{
    @Id
    private String ratingId;
     private String userId;



     private int rating;
     private String Feedback;
    private String hotelId;


   @Transient
    private HotelDTO HotelDTO;

    public HotelDTO getHotelDTO() {
        return HotelDTO;
    }

    public void setHotelDTO(HotelDTO hotelDTO) {
        HotelDTO = hotelDTO;
    }

    public String getRatingId() {
        return ratingId;
    }

    public void setRatingId(String ratingId) {
        this.ratingId = ratingId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getFeedback() {
        return Feedback;
    }

    public void setFeedback(String feedback) {
        Feedback = feedback;
    }



    public String getHotelId() {
        return hotelId;
    }

    public void setHotelId(String hotelId) {
        this.hotelId = hotelId;
    }
}


