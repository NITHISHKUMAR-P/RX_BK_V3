package com.ration_shop.ration_booking.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="users", schema = "ration")
public class User {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	
	@Column(unique = true, nullable = false)
	private String phoneNumber;
	
	@Column(unique = true, nullable = false)
	private String rationNumber;
	private String email;
	private String password;
	
	@ManyToOne
	@JoinColumn(name = "shop_id", nullable = true)
	private Shop shop;
	
	@Column(nullable = false)
	private boolean aadharAuthenticated;
	
	private boolean emailVerified=false;
	
	private String otp;
	private LocalDateTime otpExpiry;
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	public User(String name, String phoneNumber, String rationNumber) {
		super();
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.rationNumber = rationNumber;
	}

	public Shop getShop() {
		return shop;
	}

	public void setShop(Shop shop) {
		this.shop = shop;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public String getRationNumber() {
		return rationNumber;
	}

	public void setRationNumber(String rationNumber) {
		this.rationNumber = rationNumber;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public boolean isAadharAuthenticated() {
		return aadharAuthenticated;
	}

	public void setAadharAuthenticated(boolean aadharAuthenticated) {
		this.aadharAuthenticated = aadharAuthenticated;
	}

	public boolean isEmailVerified() {
		return emailVerified;
	}

	public void setEmailVerified(boolean emailVerified) {
		this.emailVerified = emailVerified;
	}

	public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public LocalDateTime getOtpExpiry() {
		return otpExpiry;
	}

	public void setOtpExpiry(LocalDateTime otpExpiry) {
		this.otpExpiry = otpExpiry;
	}
	
}
