package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.TourDestinationMap;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface TourDestinationRepository extends JpaRepository<TourDestinationMap, Integer> {

    List<TourDestinationMap> findByTourId(Integer tourId);

    @Modifying
    @Transactional
    void deleteByTourId(Integer tourId);

}
