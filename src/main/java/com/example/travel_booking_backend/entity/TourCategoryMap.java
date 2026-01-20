package com.example.travel_booking_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "tour_category_map")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourCategoryMap extends BaseEntity {

    @Column(nullable = false, name = "tour_id")
    Integer tourId;

    @Column(nullable = false, name = "category_id")
    Integer categoryId;
}
