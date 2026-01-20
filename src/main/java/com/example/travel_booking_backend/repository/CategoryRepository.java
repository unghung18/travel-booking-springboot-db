package com.example.travel_booking_backend.repository;

import com.example.travel_booking_backend.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
    Page<Category> findByNameContaining(String keyword, Pageable pageable);

    List<Category> findByIdIn(List<Integer> ids);

    boolean existsByName(String name);

}
