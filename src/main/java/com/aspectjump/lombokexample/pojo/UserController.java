package com.aspectjump.lombokexample.pojo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/users")
@Slf4j
public class UserController {
	
	@GetMapping
	public User getUser() {
		//User user = new User("Aspect with all args cons", "Jump", "");
		//user.setFirstName("Aspect with lombok");
		//user.setLastName("Jump");
		//user.setEmail("aspectjump@gmail.com");
		var user = User
				.builder()
				.firstName("Aspect with builder pattern")
				.lastName("Jump")
				.email("aspectjump@gmail.com")
				.build();
		log.info(user.toString());
		return user;
	}
	
}
