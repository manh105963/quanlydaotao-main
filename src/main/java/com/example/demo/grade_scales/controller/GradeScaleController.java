package com.example.demo.grade_scales.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.grade_scales.model.entity.GradeScale;
import com.example.demo.grade_scales.service.GradeScaleService;

@RestController
@RequestMapping("/api/grade-scales")
@CrossOrigin
public class GradeScaleController {
    private final GradeScaleService service;

    public GradeScaleController(GradeScaleService service) {
        this.service = service;
    }

    @GetMapping
    public List<GradeScale> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public GradeScale getById(@PathVariable UUID id) {
        return service.getById(id);
    }

    @PostMapping
    public GradeScale create(@RequestBody GradeScale gradeScale) {
        return service.create(gradeScale);
    }

    @PutMapping("/{id}")
    public GradeScale update(@PathVariable UUID id, @RequestBody GradeScale gradeScale) {
        return service.update(id, gradeScale);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable UUID id) {
        service.delete(id);
    }

    @GetMapping("/search")
    public List<GradeScale> search(@RequestParam String scale_code) {
        return service.search(scale_code);
    }
}
