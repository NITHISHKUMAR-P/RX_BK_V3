package com.ration_shop.ration_booking.DTO;

import java.security.PrivateKey;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * DTO for capturing basic user registration info.
 */
public class BasicInfoDTO {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Ration number is required")
    private String rationNumber;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;
    
    private String otp;

    // Constructors
    public BasicInfoDTO() {}

    public BasicInfoDTO(String name, String rationNumber, String email) {
        this.name = name;
        this.rationNumber = rationNumber;
        this.email = email;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRationNumber() {
        return rationNumber;
    }

    public void setRationNumber(String rationNumber) {
        this.rationNumber = rationNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}
    
    
}
