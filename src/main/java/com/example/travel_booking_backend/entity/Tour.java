package com.example.travel_booking_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;


@Entity
@Table(name = "tours")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Tour extends BaseEntity {

    @Column(nullable = false, unique = true)
    String code;

    @Column(nullable = false, unique = true)
    String name;

    @Column(columnDefinition = "TEXT")
    String summary;

    @Column(columnDefinition = "TEXT")
    String description;

    Integer durationDays;
    Integer durationNights;

    BigDecimal basePrice;
    Integer maxPeople;
    Integer minAge;

    @Column(columnDefinition = "TEXT")
    String imageUrls;

    @Column(nullable = false)
    String thumbnailUrl;

    @Column(nullable = false)
    boolean isActive;

    boolean isFeatured = false;

    @PrePersist
    void prePersist() {
        isActive = true;
    }
}

