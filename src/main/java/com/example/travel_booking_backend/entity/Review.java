package com.example.travel_booking_backend.entity;


import com.example.travel_booking_backend.enums.CommentType;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@Table(name = "review")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Review extends BaseEntity {

    @Column(nullable = false, name = "tour_id")
    Integer tourId;

    @Column(nullable = false, name = "user_id")
    Integer userId;

    @Column(nullable = false)
    Integer rating;

    @Column(columnDefinition = "TEXT")
    String comment;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    CommentType type;
}
