package com.sportcenter.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sportcenter.booking.model.Court;

public interface CourtRepository extends JpaRepository<Court, Long> {
}