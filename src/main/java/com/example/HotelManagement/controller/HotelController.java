package com.example.HotelManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.HotelManagement.createpassword.CreatePassword;
import com.example.HotelManagement.dao.HotelDao;
import com.example.HotelManagement.email.EmailSender;
import com.example.HotelManagement.entity.ContactUs;
import com.example.HotelManagement.entity.Hotel;
import com.example.HotelManagement.entity.Otp;
import com.example.HotelManagement.entity.RoomBooking;
import com.example.HotelManagement.passwordsend.SendPassword;
import com.example.HotelManagement.service.HotelService;

@Controller
public class HotelController {

	@Autowired
	private HotelService service;

	@Autowired
	private SendPassword user1;

	@Autowired
	private HotelDao user2;

	@Autowired
	private CreatePassword user3;

	@GetMapping("/")
	public String openApp() {
		return "register";
	}

	@GetMapping("/register")
	public String showRegisterPage() {
		return "register";
	}

	@PostMapping("/register")
	public String doRegister(Hotel user, Model model) {
		boolean isRegistered = service.doRegister(user);
		if (isRegistered) {
			model.addAttribute("msg", "Registration Successful! Please login.");
			return "login";
		} else {
			model.addAttribute("msg", "Registration Failed. Try Again! Please use a different email or username.");
			return "register";
		}
	}

	@GetMapping("/login")
	public String showLogin() {
		return "login";
	}

	@PostMapping("/login")
	public String loginPage(Hotel user, Model model) {
		boolean isLogin = service.loginPage(user);
		if (isLogin) {
			return "home";
		} else {
			model.addAttribute("msg", "Invalid Credentials!");
			return "login";
		}
	}

	@GetMapping("/forgot-password")
	public String forgotPassword() {
		return "forgot";
	}

	@PostMapping("/forgot-password")
	public String sendOtp(Hotel user, Otp otpObj, Model model) {
		boolean emailExists = service.doForgotPassword(user);

		if (emailExists) {

			String otp = EmailSender.emailesend(user);
			otpObj.setOtp(otp);
			service.saveOtp(otpObj);

			String pass = user3.createPassword();
			boolean updated = user2.setPassword(user.getEmail(), pass);

			if (updated) {
				user1.sendPassword(pass, user);
				model.addAttribute("msg1", "OTP sent to your email and password updated!");
			} else {
				model.addAttribute("msg2", "Password update failed!");
			}

			model.addAttribute("email", user.getEmail());
			return "otp";
		} else {
			model.addAttribute("msg2", "Email not found. Please try again.");
			return "forgot";
		}
	}

	@GetMapping("/otp")
	public String showOtpPage() {
		return "otp";
	}

	@PostMapping("/otp")
	public String verifyOtp(String otp, Otp otpObj, Model model, Hotel user) {
		boolean isCorrect = service.checkOtp(otp, otpObj);
		if (isCorrect) {
			model.addAttribute("msg", "OTP verified successfully!");
			return "login";
		} else {
			model.addAttribute("msg2", "Invalid OTP. Try again.");
			return "otp";
		}
	}

	@GetMapping("/contactus")
	public String showcontactus() {
		return "contact";
	}

	@PostMapping("/contactus")
	public String contactUs(ContactUs user, Model model) {
		boolean isInsert = service.contactUs(user);

		if (isInsert) {
			model.addAttribute("msg", "Receive information successfully , We will tell after soon");
			return "contact";
		} else {
			model.addAttribute("msg1", "Please fill all information");
			return "contact";
		}
	}

	@GetMapping("/date")
	public String LookRoom() {
		return "home";
	}

	@PostMapping("/date")
	public String bookRoom(RoomBooking user , Model model) {
		boolean isRight = service.bookRoom(user);

		if (isRight) {
	        model.addAttribute("inf1", "✅ Room successfully booked!");
	        return "home";
	    } else {
	        model.addAttribute("inf2", "❌ Selected dates are already booked. Please choose another date range.");
	        return "home";
	    }

	}

}
