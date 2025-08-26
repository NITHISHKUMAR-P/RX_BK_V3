package com.ration_shop.ration_booking.DTO;


import jakarta.validation.constraints.NotBlank;

public class SetPasswordDTO {

    @NotBlank
    private String password;

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}
