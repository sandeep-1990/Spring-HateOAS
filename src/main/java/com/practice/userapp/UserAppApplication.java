package com.practice.userapp;

import com.practice.userapp.entity.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserAppApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserAppApplication.class, args);

		User user = new User();
		user.setName("abc");
		System.out.println(user);
	}

}
