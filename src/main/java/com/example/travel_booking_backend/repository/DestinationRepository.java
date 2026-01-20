package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.Destination;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DestinationRepository extends JpaRepository<Destination, Integer> {

    Page<Destination> findByNameContaining(String keyword, Pageable pageable);

    boolean existsByCode(String code);

    boolean existsByName(String name);
}
