package com.user.service.ServiceImpl;

import com.user.service.Entity.HotelDTO;
import com.user.service.Entity.Rating;
import com.user.service.Entity.UserEntity;
import com.user.service.Exception.ResourceNotFoundException;
import com.user.service.External.Service.HotelService;
import com.user.service.Repositories.UserRepository;
import com.user.service.Service.UserService;
import jakarta.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.function.Supplier;
import java.util.stream.Collectors;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
private HotelService hotelService;
    @Autowired
    private RestTemplate restTemplate;
    private  static final Logger logger= (Logger) LoggerFactory.getLogger(UserServiceImpl.class);


    @Transactional
    @Override
    public UserEntity saveUser(UserEntity user) {
        String randomId= UUID.randomUUID().toString();
        user.setUserId(randomId);
        return userRepository.save(user);
    }

    @Override
    public List<UserEntity> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public UserEntity getUser(String UserId) {
       UserEntity user= userRepository.findById(UserId).orElseThrow(()->new ResourceNotFoundException("Resource not found On server!!"+UserId));
        //now we get rating from rating service
        //http://localhost:8083/Rating/users/12cc8212-1dbd-431a-9b6a-7c7a159aa0c2
        //in tshi way as use uper one url
        //so fro rating service call we need to object of Rating service so we need to call it as rest template

        Rating[] ratingOffers= restTemplate.getForObject("http://RATING-SERVICE/Rating/users/"+user.getUserId(), Rating[].class);

        // Log the list correctly
        logger.info("Fetched Ratings: {}", ratingOffers);
        List<Rating>rating1=Arrays.stream(ratingOffers).toList();

        List<Rating> ratingsList = rating1.stream().map(rating->{
            //api call to get the hotel service
            //http://localhost:8082/hotels/00c8f870-2fcb-4563-8217-c96f8dcbd533
//            ResponseEntity<HotelDTO>hotel = restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), HotelDTO.class);
            HotelDTO hotelDTO=hotelService.getHotel(rating.getHotelId());


            logger.info("Hotel Ratings: {}",hotelDTO );
            //set the hotel to rating
            //return the rating
            rating.setHotelDTO(hotelDTO);
            return rating;
        }).collect(Collectors.toList());

        user.setRating(ratingsList);


    return user;
    }
}
