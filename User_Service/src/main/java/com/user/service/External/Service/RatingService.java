package com.user.service.External.Service;

import com.user.service.Entity.HotelDTO;
import com.user.service.Entity.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "RATING-SERVICE")
public interface RatingService {


    @PostMapping("/Rating/create")
    public Rating createrating(Rating values);


    @GetMapping("/hotels/{HotelId}")
    Rating getRating(@PathVariable String hotelId);

    @PutMapping("/rating/{ratingId}")
    Rating putrating(@PathVariable String ratingId,Rating rating);

    @DeleteMapping("/rating/{ratingId}")
    Rating delete(@PathVariable String ratingId);
}
