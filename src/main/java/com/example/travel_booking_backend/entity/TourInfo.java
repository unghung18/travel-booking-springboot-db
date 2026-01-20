package com.example.travel_booking_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "tour_info")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourInfo extends BaseEntity {

    @Column(nullable = false, name = "tour_id")
    Integer tourId;

    String departure;
    String departureTime;
    String returnTime;

    @Column(columnDefinition = "TEXT")
    String included;

    @Column(columnDefinition = "TEXT")
    String notIncluded;
    String map;
}
