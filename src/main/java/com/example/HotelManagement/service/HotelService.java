package com.example.HotelManagement.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HotelManagement.dao.HotelDao;
import com.example.HotelManagement.entity.ContactUs;
import com.example.HotelManagement.entity.Hotel;
import com.example.HotelManagement.entity.Otp;
import com.example.HotelManagement.entity.RoomBooking;

@Service
public class HotelService {

    @Autowired
    private HotelDao dao;

    public boolean doRegister(Hotel user) {
        return dao.doRegister(user);
    }

    public boolean loginPage(Hotel user) {
        return dao.loginPage(user);
    }

    public boolean doForgotPassword(Hotel user) {
        return dao.doForgotPassword(user);
    }

    public boolean checkOtp(String otp, Otp user) {
        return dao.checkOtp(otp, user);
    }

    public void saveOtp(Otp otp) {
        dao.saveOtp(otp);
    }

	public boolean contactUs(ContactUs user) {
		return dao.contactUs(user);
	}

	public boolean bookRoom(RoomBooking user) {
          return dao.bookRoom(user);		
	}

    
}
