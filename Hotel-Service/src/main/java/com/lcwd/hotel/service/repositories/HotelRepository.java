package com.lcwd.hotel.service.repositories;

import com.lcwd.hotel.service.entities.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HotelRepository extends JpaRepository<Hotel,String>{

}
