package com.example.travel_booking_backend.entity;

import com.example.travel_booking_backend.enums.DiscountType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "tour_sales")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TourSale extends BaseEntity {

    @Column(nullable = false, name = "tour_id")
    Integer tourId;

    @Enumerated(EnumType.STRING)
    DiscountType discountType;

    BigDecimal discountValue;

    LocalDateTime startAt;
    LocalDateTime endAt;

    @Column(nullable = false)
    boolean isActive = true;

    @PrePersist
    void prePersist() {
        isActive = true;
    }
}
