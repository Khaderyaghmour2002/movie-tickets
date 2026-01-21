package com.example.movietickets.booking.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class BookingCreateRequest {
    @NotNull(message = "showtimeId is required")
    public Long showtimeId;

    @NotBlank(message = "customerName is required")
    public String customerName;

    @NotBlank(message = "seatNumber is required")
    public String seatNumber;
}
