package com.week5.springSecurityHomeWork;

import com.week5.springSecurityHomeWork.entities.User;
import com.week5.springSecurityHomeWork.services.JwtService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringSecurityHomeWorkApplicationTests {

    @Autowired
    private JwtService jwtService;

	@Test
	void contextLoads() {

        User user = new User(4L,"mayank@gmailcom","1234","Mayank");

        String token = jwtService.generateToken(user);

        System.out.println(token);

        Long id = jwtService.getUserIdFromToken(token);

        System.out.println(id);

	}

}
