package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.DestinationSection;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DestinationSectionRepository extends JpaRepository<DestinationSection, Integer> {
    List<DestinationSection> findByDestinationId(Integer id);
}
