package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.TourSale;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface TourSaleRepository extends JpaRepository<TourSale, Integer> {

    @Query("""
                SELECT ts
                FROM TourSale ts
                WHERE ts.tourId IN :tourIds
                  AND :currentDate BETWEEN ts.startAt AND ts.endAt
            """)
    List<TourSale> findActiveSales(
            @Param("tourIds") List<Integer> tourIds,
            @Param("currentDate") LocalDateTime currentDate
    );
}
