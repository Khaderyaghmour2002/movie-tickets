package com.example.movietickets.booking;

import com.example.movietickets.common.ConflictException;
import com.example.movietickets.showtime.Showtime;
import com.example.movietickets.showtime.ShowtimeService;
import com.example.movietickets.booking.dto.BookingCreateRequest;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    private final BookingRepository repo;
    private final ShowtimeService showtimeService;

    public BookingService(BookingRepository repo, ShowtimeService showtimeService) {
        this.repo = repo;
        this.showtimeService = showtimeService;
    }

    public Booking book(BookingCreateRequest req) {
        // simple pre-check
        if (repo.existsByShowtimeIdAndSeatNumber(req.showtimeId, req.seatNumber)) {
            throw new ConflictException("Seat already booked for this showtime: " + req.seatNumber);
        }

        Showtime showtime = showtimeService.getById(req.showtimeId);

        Booking b = new Booking();
        b.setShowtime(showtime);
        b.setCustomerName(req.customerName);
        b.setSeatNumber(req.seatNumber);

        return repo.save(b);
    }
}
