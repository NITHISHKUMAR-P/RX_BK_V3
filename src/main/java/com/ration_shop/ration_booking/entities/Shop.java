package com.ration_shop.ration_booking.entities;

import jakarta.persistence.*;
import java.util.List;
 
@Entity
@Table(name = "shops", schema = "ration")
public class Shop {
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long shopId;
	 
	    private String shopName;
	    private String location;
	 
	    // One shop has many users
	    @OneToMany(mappedBy = "shop")
	    private List<User> users;
	 
	    // --- Getters and Setters ---
	    public Long getShopId() {
	        return shopId;
	    }
	 
	    public void setShopId(Long shopId) {
	        this.shopId = shopId;
	    }
	 
	    public String getShopName() {
	        return shopName;
	    }
	 
	    public void setShopName(String shopName) {
	        this.shopName = shopName;
	    }
	 
	    public String getLocation() {
	        return location;
	    }
	 
	    public void setLocation(String location) {
	        this.location = location;
	    }
	 
	    public List<User> getUsers() {
	        return users;
	    }
	 
	    public void setUsers(List<User> users) {
	        this.users = users;
	    }
}