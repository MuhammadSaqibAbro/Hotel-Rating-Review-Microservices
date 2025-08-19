package com.lcwd.rating.service.ratingService.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.rating.service.entities.Rating;
import com.lcwd.rating.service.exception.ResourceNotFoundException;
import com.lcwd.rating.service.ratingService.RatingService;
import com.lcwd.rating.service.repository.RatingRepository;


@Service
public class RatingServiceImpl implements RatingService{
     
	@Autowired
	private RatingRepository ratingRepository;
	
	// create rating 
	@Override
	public Rating addRating(Rating rating) {
		String id=UUID.randomUUID().toString();
		rating.setRatingId(id);
		
      Rating savedRating=this.ratingRepository.save(rating);
		return savedRating;
	}
	
	// getsingle rating

	@Override
	public Rating getRatingById(String ratingId) {
	  Rating singleRating= this.ratingRepository.findById(ratingId).orElseThrow(() -> new ResourceNotFoundException("Rating with this id not found !!"));
		return singleRating;
	}
	
	
    // get all rating
	@Override
	public List<Rating> getAllRating() {
		List<Rating> allRatings=this.ratingRepository.findAll();
		return allRatings;
	}
    // get All Rating By User Id
	@Override
	public List<Rating> getAllRatingByUserId(String userId) {
	 List<Rating> ratingListByUser=this.ratingRepository.findByUserId(userId);
		return ratingListByUser;
	}

	@Override
	public List<Rating> getAllRatingByHotelId(String hotelId) {
	 List<Rating> ratingListByHotel=this.ratingRepository.findByHotelId(hotelId);
		return ratingListByHotel;
	}

}
