package com.example.movietickets.booking;

import com.example.movietickets.booking.dto.BookingCreateRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService service;

    public BookingController(BookingService service) {
        this.service = service;
    }

    @PostMapping
    public Booking create(@Valid @RequestBody BookingCreateRequest req) {
        return service.book(req);
    }
}
