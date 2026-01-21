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
public class ShowtimeOverlapTest {

    @Autowired MockMvc mvc;

    @Test
    void shouldRejectOverlappingShowtimesSameTheater() throws Exception {
        // create movie
        String movieBody = """
        {"title":"Movie A","genre":"Action","duration":120,"rating":7.5,"releaseYear":2020}
        """;
        String movieJson = mvc.perform(post("/api/movies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(movieBody))
                .andExpect(status().isOk())
                .andReturn().getResponse().getContentAsString();

        // quick beginner trick: movie id will be 1 in fresh H2 db
        long movieId = 1;

        String s1 = """
        {
          "movieId": %d,
          "theater": "Theater-1",
          "startTime": "2026-01-21T10:00:00",
          "endTime":   "2026-01-21T12:00:00",
          "price": 35.00
        }
        """.formatted(movieId);

        String s2Overlap = """
        {
          "movieId": %d,
          "theater": "Theater-1",
          "startTime": "2026-01-21T11:00:00",
          "endTime":   "2026-01-21T13:00:00",
          "price": 35.00
        }
        """.formatted(movieId);

        mvc.perform(post("/api/showtimes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(s1))
                .andExpect(status().isOk());

        mvc.perform(post("/api/showtimes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(s2Overlap))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Showtime overlaps with an existing showtime in theater: Theater-1"));
    }
}
