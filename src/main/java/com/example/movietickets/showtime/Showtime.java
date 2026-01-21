package com.example.movietickets.showtime;

import com.example.movietickets.movie.Movie;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Showtime {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "movie is required")
    @ManyToOne(optional = false)
    private Movie movie;

    @NotBlank(message = "theater is required")
    private String theater;

    @NotNull(message = "start_time is required")
    private LocalDateTime startTime;

    @NotNull(message = "end_time is required")
    private LocalDateTime endTime;

    @NotNull(message = "price is required")
    @DecimalMin(value = "0.0", inclusive = false, message = "price must be > 0")
    private BigDecimal price;

    public Showtime() {}

    public Long getId() { return id; }
    public Movie getMovie() { return movie; }
    public String getTheater() { return theater; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getEndTime() { return endTime; }
    public BigDecimal getPrice() { return price; }

    public void setMovie(Movie movie) { this.movie = movie; }
    public void setTheater(String theater) { this.theater = theater; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
    public void setEndTime(LocalDateTime endTime) { this.endTime = endTime; }
    public void setPrice(BigDecimal price) { this.price = price; }
}
