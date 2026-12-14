package com.sportcenter.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sportcenter.booking.model.Court;

public interface CourtRepository extends JpaRepository<Court, Long> {
}

//this is the only part of the code that can communicate with the database