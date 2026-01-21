package com.example.movietickets.showtime.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class ShowtimeUpdateRequest {
    @NotNull(message = "movieId is required")
    public Long movieId;

    @NotBlank(message = "theater is required")
    public String theater;

    @NotNull(message = "start_time is required")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    public LocalDateTime startTime;

    @NotNull(message = "end_time is required")
    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    public LocalDateTime endTime;

    @NotNull(message = "price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "price must be > 0")
    public BigDecimal price;
}
