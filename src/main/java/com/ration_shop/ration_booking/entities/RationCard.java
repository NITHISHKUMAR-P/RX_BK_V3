package com.ration_shop.ration_booking.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ration_card", schema = "ration")
@IdClass(RationCardId.class)
public class RationCard {
	@Id
    private String rationNumber;

    
    @ManyToOne
    @JoinColumn(name = "ration_shop_id")
    private Shop rationShop;

    @Column(nullable = false, unique = true)
    private String aadhaarNumber;

 

    @Column(nullable = true, unique = true)
    private String phoneNumber;
    
    public RationCard() {
		// TODO Auto-generated constructor stub
	}

    public RationCard(String rationNumber, String aadhaarNumber, String phoneNumber, Shop rationShop) {
		super();
		this.rationNumber = rationNumber;
		this.aadhaarNumber = aadhaarNumber;
		this.phoneNumber = phoneNumber;
		
		this.rationShop = rationShop;
	}

	// Getters and Setters
 
    public String getRationNumber() {
        return rationNumber;
    }
 
    public void setRationNumber(String rationNumber) {
        this.rationNumber = rationNumber;
    }
 
    public String getAadhaarNumber() {
        return aadhaarNumber;
    }
 
    public void setAadhaarNumber(String aadhaarNumber) {
        this.aadhaarNumber = aadhaarNumber;
    }
 
    public String getPhoneNumber() {
        return phoneNumber;
    }
 
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
 
    public Shop getRationShop() {
        return rationShop;
    }
 
    public void setRationShop(Shop rationShop) {
        this.rationShop = rationShop;
    }
}
