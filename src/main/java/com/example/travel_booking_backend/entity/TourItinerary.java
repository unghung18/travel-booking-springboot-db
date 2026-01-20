package com.example.travel_booking_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "tour_itineraries")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourItinerary extends BaseEntity {

    @Column(name = "tour_id", nullable = false)
    Integer tourId;

    @Column(nullable = false)
    Integer dayNumber;

    @Column(columnDefinition = "TEXT", nullable = false)
    String content;

    @Column(columnDefinition = "TEXT")
    String imageUrl;

    @Column(columnDefinition = "TEXT")
    String imageCaption;
}
