package com.example.demo.grade_scales.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.demo.grade_scales.model.entity.GradeScale;
import com.example.demo.grade_scales.repository.GradeScaleRepository;

@Service
public class GradeScaleService {
    private final GradeScaleRepository repo;

    public GradeScaleService(GradeScaleRepository repo) {
        this.repo = repo;
    }

    public List<GradeScale> getAll() {
        return repo.findAll();
    }

    public GradeScale getById(UUID id) {
        return repo.findById(id).orElse(null);
    }

    public GradeScale create(GradeScale gradeScale) {
        if (gradeScale.getCreatedAt() == null) {
            gradeScale.setCreatedAt(LocalDateTime.now());
        }
        if (gradeScale.getIsActive() == null) {
            gradeScale.setIsActive(true);
        }
        return repo.save(gradeScale);
    }

    public GradeScale update(UUID id, GradeScale gradeScale) {
        GradeScale old = getById(id);
        if (old == null) return null;

        old.setScaleCode(gradeScale.getScaleCode());
        old.setMinScore(gradeScale.getMinScore());
        old.setMaxScore(gradeScale.getMaxScore());
        old.setLetterGrade(gradeScale.getLetterGrade());
        old.setGpaValue(gradeScale.getGpaValue());
        old.setIsPass(gradeScale.getIsPass());
        old.setIsActive(gradeScale.getIsActive());
        old.setUpdatedAt(LocalDateTime.now());

        return repo.save(old);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }

    public List<GradeScale> search(String scaleCode) {
        return repo.findByScaleCodeContainingIgnoreCase(scaleCode);
    }
}
