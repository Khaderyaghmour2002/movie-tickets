package com.example.movietickets.showtime;

import com.example.movietickets.showtime.dto.ShowtimeCreateRequest;
import com.example.movietickets.showtime.dto.ShowtimeUpdateRequest;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/showtimes")
public class ShowtimeController {

    private final ShowtimeService service;

    public ShowtimeController(ShowtimeService service) {
        this.service = service;
    }

    @PostMapping
    public Showtime create(@Valid @RequestBody ShowtimeCreateRequest req) {
        return service.create(req);
    }

    @GetMapping("/{id}")
    public Showtime get(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Showtime update(@PathVariable Long id, @Valid @RequestBody ShowtimeUpdateRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
