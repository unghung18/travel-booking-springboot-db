package com.example.travel_booking_backend.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "destinations")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Destination extends  BaseEntity {

    @Column(nullable = false, unique = true)
    String code;

    @Column(nullable = false, unique = true)
    String name;

    @Column(nullable = false)
    String title;

    @Column(nullable = false)
    String bannerUrl;

    @Column(nullable = false)
    String thumbnailUrl;

    @Column(columnDefinition = "TEXT")
    String description;
}

