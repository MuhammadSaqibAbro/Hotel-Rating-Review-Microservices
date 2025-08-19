package com.lcwd.hotel.service.hotelService;

import java.util.List;

import com.lcwd.hotel.service.entities.Hotel;

public interface HotelService {
	
	// ceate
	Hotel createHotel(Hotel hotel);
	
	// get All hotel
	
	List<Hotel> getAllHotel();
	
	
	// get Single hotel
	Hotel getHotel(String hotelId);

}
