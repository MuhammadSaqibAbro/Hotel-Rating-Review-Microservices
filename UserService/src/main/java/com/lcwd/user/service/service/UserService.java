package com.lcwd.user.service.service;

import java.util.List;

import com.lcwd.user.service.entities.User;

public interface UserService {
	
	User createUser(User user);
	
	List<User> getALlUsers();
	
	User getUser(String userId);

}
