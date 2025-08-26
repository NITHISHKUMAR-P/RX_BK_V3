package com.ration_shop.ration_booking.services;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

//@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendOtpEmail(String to, String otp) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(to);
        message.setSubject("Your OTP Code");
        message.setText("Your OTP is: " + otp);
        message.setFrom("2003nithishkumar@gmail.com"); // must match Gmail user

        System.out.println("📧 Attempting to send OTP to " + to);
        mailSender.send(message);
        System.out.println("✅ OTP mail sent to " + to);
    }
}
