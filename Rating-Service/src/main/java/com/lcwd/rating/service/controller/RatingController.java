package com.lcwd.rating.service.controller;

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


import com.lcwd.rating.service.entities.*;
import com.lcwd.rating.service.ratingService.RatingService;
@RestController
@RequestMapping("/ratting")
public class RatingController {
	
	@Autowired
	private RatingService ratingService;
	
	
	// create rating
	@PostMapping
	public ResponseEntity<Rating> createRatting(@RequestBody Rating rating){
		return ResponseEntity.status(HttpStatus.CREATED).body(ratingService.addRating(rating));
		
		
	}
	
	
	// get all ratings
	@GetMapping
	public ResponseEntity<List<Rating>> getAllRating(){
		return ResponseEntity.ok(this.ratingService.getAllRating());
	}
	
	
	// get single rating 
	@GetMapping("/{rattingId}")
	public ResponseEntity<Rating> getHotel(@PathVariable("rattingId") String rattingId) {
		return ResponseEntity.status(HttpStatus.OK).body(this.ratingService.getRatingById(rattingId));
		
	}
	
	//get all by user id
	@GetMapping("/users/{userId}")
	public ResponseEntity<List<Rating>> getAllRatingByUserId(@PathVariable("userId") String userId){
		return ResponseEntity.ok(this.ratingService.getAllRatingByUserId(userId));
	}
	
	//get all by hotel id
	@GetMapping("/hotel/{hotelId}")
	public ResponseEntity<List<Rating>> getAllRatingByhotelId(@PathVariable("hotelId") String hotelId){
		return ResponseEntity.ok(this.ratingService.getAllRatingByHotelId(hotelId));
	}

}
