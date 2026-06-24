package com.abc.nasim.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abc.nasim.entity.User;
import com.abc.nasim.repostroy.UserRepostroy;

@Service
public class UserService {
	@Autowired
	UserRepostroy userRepo;
	
	public User login(String username, String password) {
        return userRepo.findByUsernameAndPassword(username, password);
    }
}
