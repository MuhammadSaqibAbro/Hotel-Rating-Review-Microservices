package com.lcwd.hotel.service.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/staff")
public class SatffController {
	//only for checkig prpose not forother purpose  
	
	@GetMapping
	  List<String> getAllStaff(){
		
		List<String> staffList=new ArrayList<>();
		staffList.add("Saqib Abro");
		staffList.add("Taqi Shah");
		staffList.add("Asad Shaikh");
		staffList.add("Inam");
		return staffList;
		
		
	}
	

}