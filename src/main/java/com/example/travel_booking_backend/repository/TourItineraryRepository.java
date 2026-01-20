package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.TourItinerary;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface TourItineraryRepository extends JpaRepository<TourItinerary, Integer> {

    List<TourItinerary> findByTourId(Integer id);

    @Modifying
    @Transactional
    void deleteByTourId(Integer tourId);

}
