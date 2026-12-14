package com.sportcenter.booking.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sportcenter.booking.model.Court;
import com.sportcenter.booking.repository.CourtRepository;

@RestController
@RequestMapping("/api/courts")
public class CourtController {

    private final CourtRepository courtRepository;

    // Dependency Injection
    public CourtController(CourtRepository courtRepository) {
        this.courtRepository = courtRepository;
    }

    
    @GetMapping
    public List<Court> getAllCourts() {
        return courtRepository.findAll();
    }

    @PostMapping
    public Court createCourt(@RequestBody Court court) {
        return courtRepository.save(court);
    }

   
    @DeleteMapping("/{id}")
    public void deleteCourt(@PathVariable Long id) {
        courtRepository.deleteById(id);
    }
}