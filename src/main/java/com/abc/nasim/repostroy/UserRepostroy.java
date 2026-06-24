package com.abc.nasim.repostroy;

import org.springframework.data.jpa.repository.JpaRepository;

import com.abc.nasim.entity.User;

public interface UserRepostroy extends JpaRepository<User,Integer> {
	
	User findByUsernameAndPassword(String username,String password);

}
