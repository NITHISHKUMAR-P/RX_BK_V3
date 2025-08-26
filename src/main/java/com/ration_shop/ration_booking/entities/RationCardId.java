package com.ration_shop.ration_booking.entities;

import java.io.Serializable;

public class RationCardId implements Serializable{
	private String rationNumber;
    private Long rationShop; // matches RationShop primary key type
 
    public RationCardId() {}
    public RationCardId(String rationNumber, Long rationShop) {
        this.rationNumber = rationNumber;
        this.rationShop = rationShop;
    }
 
    // equals() and hashCode() must be implemented
    @Override
    public boolean equals(Object o) {
        if(this == o) return true;
        if(o == null || getClass() != o.getClass()) return false;
        RationCardId that = (RationCardId) o;
        return rationNumber.equals(that.rationNumber) && rationShop.equals(that.rationShop);
    }
 
    @Override
    public int hashCode() {
        return rationNumber.hashCode() + rationShop.hashCode();
    }
}