package com.sportcenter.booking.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sportcenter.booking.model.Booking;
import com.sportcenter.booking.model.Court;
import com.sportcenter.booking.repository.BookingRepository;
import com.sportcenter.booking.repository.CourtRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final CourtRepository courtRepository;

    public BookingService(BookingRepository bookingRepository, CourtRepository courtRepository) {
        this.bookingRepository = bookingRepository;
        this.courtRepository = courtRepository;
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking createBooking(Booking booking) {
        // 1. Validate that end time is strictly after start time
        if (!booking.getEndTime().isAfter(booking.getStartTime())) {
            throw new IllegalArgumentException("End time must be after start time.");
        }

        // 2. Verify that the selected court exists in the database
        Long courtId = booking.getCourt().getId();
        Court court = courtRepository.findById(courtId)
                .orElseThrow(() -> new IllegalArgumentException("Selected court does not exist."));

        // 3. Check for overlapping bookings on the same court and date
        List<Booking> overlaps = bookingRepository.findOverlappingBookings(
                courtId,
                booking.getBookingDate(),
                booking.getStartTime(),
                booking.getEndTime()
        );

        if (!overlaps.isEmpty()) {
            throw new IllegalArgumentException("This court is already booked for the selected time slot.");
        }

        // 4. Attach the full Court entity and save to PostgreSQL
        booking.setCourt(court);
        return bookingRepository.save(booking);
    }

    public void deleteBooking(Long id) {
        bookingRepository.deleteById(id);
    }
}
