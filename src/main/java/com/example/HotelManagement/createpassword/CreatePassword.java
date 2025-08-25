package com.example.HotelManagement.createpassword;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class CreatePassword {
     Random rd = new Random();
     
     
	public  String	 createPassword() {
		
		
		String str = rd.nextInt() +"%&*";
		
		String password = "User"+str;
		return password;
	}
}

