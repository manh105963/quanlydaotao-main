package com.example.demo.grade_scales.repository;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.grade_scales.model.entity.GradeScale;

public interface GradeScaleRepository extends JpaRepository<GradeScale, UUID> {
    List<GradeScale> findByScaleCodeContainingIgnoreCase(String scaleCode);
}
