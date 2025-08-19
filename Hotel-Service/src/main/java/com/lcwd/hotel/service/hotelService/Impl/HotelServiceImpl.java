package com.lcwd.hotel.service.hotelService.Impl;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lcwd.hotel.service.entities.Hotel;
import com.lcwd.hotel.service.exception.ResourceNotFoundException;
import com.lcwd.hotel.service.hotelService.HotelService;
import com.lcwd.hotel.service.repositories.HotelRepository;

@Service
public class HotelServiceImpl implements HotelService {
	
	@Autowired
    public HotelRepository hotelService;
	@Override
	public Hotel createHotel(Hotel hotel) {
		String hotelId=UUID.randomUUID().toString();
		hotel.setId(hotelId);
		Hotel savedHotel=this.hotelService.save(hotel);
		return savedHotel;
	}

	@Override
	public List<Hotel> getAllHotel() {
		List<Hotel> hotelList=this.hotelService.findAll();
		return hotelList;
	}

	@Override
	public Hotel getHotel(String hotelId) {
		Hotel fetchedHotel=this.hotelService.findById(hotelId).orElseThrow(()-> new ResourceNotFoundException("Hoet with given id not found !!"));
		return fetchedHotel;
	}

}
