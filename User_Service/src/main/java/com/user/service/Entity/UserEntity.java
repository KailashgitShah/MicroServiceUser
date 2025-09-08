package com.user.service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Entity
@Table(name = "micro_users")
public class UserEntity {

    @Id
  private String userId;

    @Column(name="User_name")
    private  String name;

    @Column(name="User_Password")
    private String  password;


    @Column(name="User_Email")
    private  String email;


    @Transient
    private List<Rating>rating;

//    @Transient
//    private HotelDTO HotelDTO;
//
//    public com.user.service.Entity.HotelDTO getHotelDTO() {
//        return HotelDTO;
//    }
//
//    public void setHotelDTO(com.user.service.Entity.HotelDTO hotelDTO) {
//        HotelDTO = hotelDTO;
//    }

    public List<Rating> getRating() {
        return rating;
    }

    public void setRating(List<Rating> rating) {
        this.rating = rating;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
