package com.ration_shop.ration_booking.DTO;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class OtpRequestDTO {

    @Email(message = "Valid email is required")
    @NotBlank(message = "Email is required")
    private String email;

    public OtpRequestDTO() {}

    public OtpRequestDTO(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}

