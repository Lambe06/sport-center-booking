package com.sportcenter.booking.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sportcenter.booking.model.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    // Find all bookings that overlap with the requested time slot on the same court and date
    @Query("SELECT b FROM Booking b WHERE b.court.id = :courtId " +
           "AND b.bookingDate = :date " +
           "AND b.startTime < :endTime " +
           "AND b.endTime > :startTime")
    List<Booking> findOverlappingBookings(
            @Param("courtId") Long courtId,
            @Param("date") LocalDate date,
            @Param("startTime") LocalTime startTime,
            @Param("endTime") LocalTime endTime
    );
}
