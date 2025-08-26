package com.ration_shop.ration_booking.DTO;

public class UserDto {
    private String rationNo;
    private String name;
    private String email;

    // ✅ getters & setters
    public String getRationNo() { return rationNo; }
    public void setRationNo(String rationNo) { this.rationNo = rationNo; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
