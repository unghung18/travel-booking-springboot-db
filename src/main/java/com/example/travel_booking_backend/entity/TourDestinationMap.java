package com.example.travel_booking_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "tour_destination_map")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourDestinationMap extends BaseEntity {

    @Column(nullable = false, name = "tour_id")
    Integer tourId;

    @Column(nullable = false, name = "destination_id")
    Integer destinationId;
}
