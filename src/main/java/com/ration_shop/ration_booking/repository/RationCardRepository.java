package com.ration_shop.ration_booking.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ration_shop.ration_booking.entities.RationCard;
import com.ration_shop.ration_booking.entities.RationCardId;

@Repository
public interface RationCardRepository extends JpaRepository<RationCard, RationCardId> {
    Optional<RationCard> findByRationNumber(String rationNumber);
    Optional<RationCard> findByAadhaarNumber(String aadhaarNumber);
    Optional<RationCard> findByPhoneNumber(String phoneNumber);
    List<RationCard> findByRationShopShopId(Long rationShopId);
}
