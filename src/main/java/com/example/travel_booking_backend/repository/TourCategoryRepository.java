package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.TourCategoryMap;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.List;

public interface TourCategoryRepository extends JpaRepository<TourCategoryMap, Integer> {
    List<TourCategoryMap> findByTourId(Integer tourId);

    List<TourCategoryMap> findByTourIdIn(List<Integer> tourIds);

    @Modifying
    @Transactional
    void deleteByTourId(Integer tourId);

}
