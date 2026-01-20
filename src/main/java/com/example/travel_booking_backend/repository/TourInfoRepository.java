package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.TourInfo;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

public interface TourInfoRepository extends JpaRepository<TourInfo, Integer> {
    TourInfo findByTourId(Integer tourId);

    @Modifying
    @Transactional
    void deleteByTourId(Integer tourId);

}
