package com.ration_shop.ration_booking.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "ration_shops", schema = "ration")
public class RationShop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false, unique = true)
	private String rationNumber;
	@ManyToOne
	@JoinColumn(name = "shop_id")
	private Shop shop;
	
	public RationShop() {}

	public RationShop(String rationNumber, Shop shop) {
		super();
		this.rationNumber = rationNumber;
		this.shop = shop;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getRationNumber() {
		return rationNumber;
	}

	public void setRationNumber(String rationNumber) {
		this.rationNumber = rationNumber;
	}

	public Shop getShopName() {
		return shop;
	}

	public void setShopName(Shop shop) {
		this.shop = shop;
	}
	
	
}