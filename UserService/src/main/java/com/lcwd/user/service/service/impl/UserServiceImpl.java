package com.lcwd.user.service.service.impl;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import com.lcwd.user.service.entities.Hotel;
import com.lcwd.user.service.entities.Rating;
import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.exceptions.ResourceNotFoundException;
import com.lcwd.user.service.external.services.HotelServices;
import com.lcwd.user.service.repositories.UserRepository;
import com.lcwd.user.service.service.UserService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RestTemplate restTemplate;
    
    @Autowired
    private HotelServices hotelServices;
    
    private Logger logger = LoggerFactory.getLogger(UserServiceImpl.class);

    @Override
    public User createUser(User user) {
        String id = UUID.randomUUID().toString();
        user.setUserId(id);
        return this.userRepository.save(user);
    }

    @Override
    public List<User> getALlUsers() {
        return this.userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        // get user from database
        User user = userRepository.findById(userId)
            .orElseThrow(() -> new ResourceNotFoundException("User with given id is not found on server !! : " + userId));

        // get ratings of the user from RATING-SERVICE
        ResponseEntity<List<Rating>> ratingResponse =
            restTemplate.exchange(
                "http://RATING-SERVICE/ratting/users/" + userId,  // Corrected IP to localhost
                HttpMethod.GET,
                null,
                new ParameterizedTypeReference<List<Rating>>() {}
            );

        List<Rating> ratingsOfUsers = ratingResponse.getBody();
        logger.info("Ratings received: {}", ratingsOfUsers);
        
        
        
        
        
        
        
        
        //code for hotel
       List<Rating> listWithHotel= ratingsOfUsers.stream().map(rating ->{
        	//api call to hotel service to get he hotel 
    	   
    	  // http://localhost:8081/hotels/857165a7-2499-49b4-be2a-4bc4d6424a73
      // ResponseEntity<Hotel> forEntity= restTemplate.getForEntity("http://HOTEL-SERVICE/hotels/"+rating.getHotelId(), Hotel.class);
      Hotel hotel= this.hotelServices.getHotel(rating.getHotelId());
   //   logger.info("response status code: {} ",forEntity.getStatusCode());
      // set the hotel to rating
      rating.setHotel(hotel);
        	// return the rating
      
        	
        	return rating;
        }).collect(Collectors.toList());
        

       // user.setRatings(ratingsOfUsers);
          user.setRatings(listWithHotel);
        return user;
    }

}
