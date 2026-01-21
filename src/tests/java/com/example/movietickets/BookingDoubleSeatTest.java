package com.example.movietickets;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class BookingDoubleSeatTest {

    @Autowired MockMvc mvc;

    @Test
    void shouldNotAllowSameSeatTwice() throws Exception {
        // Create movie (id=1)
        mvc.perform(post("/api/movies")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {"title":"Movie B","genre":"Drama","duration":100,"rating":6.2,"releaseYear":2019}
                """))
                .andExpect(status().isOk());

        // Create showtime (id=1)
        mvc.perform(post("/api/showtimes")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                  "movieId": 1,
                  "theater": "Theater-2",
                  "startTime": "2026-01-21T14:00:00",
                  "endTime":   "2026-01-21T16:00:00",
                  "price": 25.00
                }
                """))
                .andExpect(status().isOk());

        // Book seat A1
        mvc.perform(post("/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {"showtimeId":1,"customerName":"Ahmad","seatNumber":"A1"}
                """))
                .andExpect(status().isOk());

        // Try book seat A1 again -> 409
        mvc.perform(post("/api/bookings")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {"showtimeId":1,"customerName":"Sara","seatNumber":"A1"}
                """))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value("Seat already booked for this showtime: A1"));
    }
}
