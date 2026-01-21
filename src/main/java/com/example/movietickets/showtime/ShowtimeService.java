package com.example.movietickets.showtime;

import com.example.movietickets.common.BadRequestException;
import com.example.movietickets.common.NotFoundException;
import com.example.movietickets.movie.Movie;
import com.example.movietickets.movie.MovieService;
import com.example.movietickets.showtime.dto.ShowtimeCreateRequest;
import com.example.movietickets.showtime.dto.ShowtimeUpdateRequest;
import org.springframework.stereotype.Service;

@Service
public class ShowtimeService {

    private final ShowtimeRepository repo;
    private final MovieService movieService;

    public ShowtimeService(ShowtimeRepository repo, MovieService movieService) {
        this.repo = repo;
        this.movieService = movieService;
    }

    public Showtime create(ShowtimeCreateRequest req) {
        if (!req.startTime.isBefore(req.endTime)) {
            throw new BadRequestException("start_time must be before end_time");
        }

        if (repo.existsOverlap(req.theater, req.startTime, req.endTime, null)) {
            throw new BadRequestException("Showtime overlaps with an existing showtime in theater: " + req.theater);
        }

        Movie movie = movieService.getById(req.movieId);

        Showtime s = new Showtime();
        s.setMovie(movie);
        s.setTheater(req.theater);
        s.setStartTime(req.startTime);
        s.setEndTime(req.endTime);
        s.setPrice(req.price);

        return repo.save(s);
    }

    public Showtime getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Showtime not found: " + id));
    }

    public Showtime update(Long id, ShowtimeUpdateRequest req) {
        if (!req.startTime.isBefore(req.endTime)) {
            throw new BadRequestException("start_time must be before end_time");
        }

        Showtime s = getById(id);

        if (repo.existsOverlap(req.theater, req.startTime, req.endTime, id)) {
            throw new BadRequestException("Showtime overlaps with an existing showtime in theater: " + req.theater);
        }

        Movie movie = movieService.getById(req.movieId);

        s.setMovie(movie);
        s.setTheater(req.theater);
        s.setStartTime(req.startTime);
        s.setEndTime(req.endTime);
        s.setPrice(req.price);

        return repo.save(s);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Showtime not found: " + id);
        }
        repo.deleteById(id);
    }
}
