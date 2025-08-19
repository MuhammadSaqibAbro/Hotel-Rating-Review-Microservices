package com.lcwd.user.service.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lcwd.user.service.entities.User;
import com.lcwd.user.service.service.UserService;


import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
@RestController
@RequestMapping("/users")
public class UserController {
	
	 private static final Logger logger = LoggerFactory.getLogger(UserController.class);
	
	
	@Autowired
	public UserService userService;
	
	// create user
	@PostMapping
	public ResponseEntity<User> createUser(@RequestBody User user) {
		
	User createdUser= this.userService.createUser(user);
	
	return ResponseEntity.status(HttpStatus.CREATED).body(createdUser);
		
	}
	
	
	// get user by id
	// yaha p ab hame ratting ko b call karna prega
	@GetMapping("/{userId}")
	@CircuitBreaker(name="ratingHotelBreaker",fallbackMethod="ratingHotelFallback")
	public ResponseEntity<User> getSingleUser(@PathVariable("userId") String userId) {
	    User user = userService.getUser(userId);
	    return ResponseEntity.ok(user);
	}
	
	
	// creating ratingHotelFallback method for circuit breaker
	public ResponseEntity<User> ratingHotelFallback(String userId,Exception ex){
		
		logger.error("Fallback executed for userId {} due to: {}", userId, ex.getMessage());
        User dummyUser = new User();
        dummyUser.setUserId("0000");
        dummyUser.setName("Dummy User");
        dummyUser.setEmail("dummy@example.com");
        dummyUser.setAbout("This user is shown because some service is down");
        
        return new ResponseEntity<>(dummyUser, HttpStatus.OK);
		
	}


	
	// get all users
	
	@GetMapping("/")
	public ResponseEntity<List<User>> getAllUsers(){
		List<User> usersList=this.userService.getALlUsers();
		return ResponseEntity.ok(usersList);
	}
	

}
