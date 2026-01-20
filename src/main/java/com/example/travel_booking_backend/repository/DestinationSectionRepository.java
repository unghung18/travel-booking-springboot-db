package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.DestinationSection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DestinationSectionRepository extends JpaRepository<DestinationSection, Integer> {
    List<DestinationSection> findByDestinationId(Integer id);

    @Modifying
    @Query("DELETE FROM DestinationSection ds WHERE ds.destinationId = :destinationId")
    void deleteByDestinationId(@Param("destinationId") Integer destinationId);

}
