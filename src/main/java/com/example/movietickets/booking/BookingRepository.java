package com.example.movietickets.booking;

import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    boolean existsByShowtimeIdAndSeatNumber(Long showtimeId, String seatNumber);
}
