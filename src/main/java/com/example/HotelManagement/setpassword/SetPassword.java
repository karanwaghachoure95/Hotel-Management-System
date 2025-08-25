package com.example.HotelManagement.setpassword;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.example.HotelManagement.dao.HotelDao;

@Component
public class SetPassword {
	
	@Autowired
	HotelDao dao;
	

	public  String setPassword(String email ,  String password) {
		boolean equal = dao.setPassword(email,password );
		
		if(equal) {
			return password;
		}else {
			System.out.println("email not found");
			return null;
		}
	}
}
