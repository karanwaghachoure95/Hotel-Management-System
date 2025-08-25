package com.example.HotelManagement.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.HotelManagement.createpassword.CreatePassword;
import com.example.HotelManagement.dao.HotelDao;
import com.example.HotelManagement.email.EmailSender;
import com.example.HotelManagement.entity.Hotel;
import com.example.HotelManagement.entity.Otp;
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
            // OTP send
            String otp = EmailSender.emailesend(user);
            otpObj.setOtp(otp);
            service.saveOtp(otpObj);

            // Password generate
            String pass = user3.createPassword();
            boolean updated = user2.setPassword(user.getEmail(), pass); // only email+pass

            if (updated) {
                user1.sendPassword(pass, user); // send mail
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
    public String verifyOtp(String otp, Otp otpObj, Model model , Hotel user) {
        boolean isCorrect = service.checkOtp(otp, otpObj);
        if (isCorrect) {
            model.addAttribute("msg", "OTP verified successfully!");          
            return "login";
        } else {
            model.addAttribute("msg2", "Invalid OTP. Try again.");
            return "otp";
        }
    }
}
