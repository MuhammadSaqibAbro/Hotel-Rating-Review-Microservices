package com.lcwd.rating.service.ratingService;

import java.util.List;

import com.lcwd.rating.service.entities.Rating;

public interface RatingService {
	// create rating 
	 Rating addRating(Rating rating);
	 

	 
	// get all rating
	 
	 List<Rating> getAllRating();
	 
	 
	// get by rating id
	 
	 Rating getRatingById(String ratingId);
	 
	 
	// get all by user id
	 
	 List<Rating> getAllRatingByUserId(String userId);
	 
	 
	// get by hotel id
	 
	 List<Rating> getAllRatingByHotelId(String hotelId);

}
