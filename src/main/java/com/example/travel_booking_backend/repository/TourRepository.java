package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.Tour;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TourRepository extends JpaRepository<Tour, Integer> {

    Page<Tour> findByNameContaining(String keyword, Pageable pageable);

    boolean existsByCode(String code);

    boolean existsByName(String name);


    @Query(
            value = """
                        SELECT DISTINCT t.*
                        FROM tours t
                        LEFT JOIN tour_destination_map tdm ON t.id = tdm.tour_id
                        WHERE (:destinationIds IS NULL 
                               OR tdm.destination_id IN (:destinationIds))
                          AND (:search IS NULL
                               OR LOWER(t.name) LIKE LOWER(CONCAT('%', :search, '%')))
                    """,
            countQuery = """
                        SELECT COUNT(DISTINCT t.id)
                        FROM tours t
                        LEFT JOIN tour_destination_map tdm ON t.id = tdm.tour_id
                        WHERE (:destinationIds IS NULL 
                               OR tdm.destination_id IN (:destinationIds))
                          AND (:search IS NULL
                               OR LOWER(t.name) LIKE LOWER(CONCAT('%', :search, '%')))
                    """,
            nativeQuery = true
    )
    Page<Tour> searchTours(
            @Param("destinationIds") List<Integer> destinationIds,
            @Param("search") String search,
            Pageable pageable
    );
}
