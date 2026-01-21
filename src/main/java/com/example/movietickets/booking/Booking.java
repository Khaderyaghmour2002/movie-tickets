package com.example.movietickets.booking;

import com.example.movietickets.showtime.Showtime;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.Instant;

@Entity
@Table(
    uniqueConstraints = @UniqueConstraint(
        name = "uk_showtime_seat",
        columnNames = {"showtime_id", "seat_number"}
    )
)
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "showtime is required")
    @ManyToOne(optional = false)
    private Showtime showtime;

    @NotBlank(message = "customerName is required")
    private String customerName;

    @NotBlank(message = "seatNumber is required")
    @Column(name = "seat_number")
    private String seatNumber;

    private Instant bookedAt = Instant.now();

    public Booking() {}

    public Long getId() { return id; }
    public Showtime getShowtime() { return showtime; }
    public String getCustomerName() { return customerName; }
    public String getSeatNumber() { return seatNumber; }
    public Instant getBookedAt() { return bookedAt; }

    public void setShowtime(Showtime showtime) { this.showtime = showtime; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }
}
