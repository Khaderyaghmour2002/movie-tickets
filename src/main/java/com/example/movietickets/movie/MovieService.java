package com.example.movietickets.movie;

import com.example.movietickets.common.NotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository repo;

    public MovieService(MovieRepository repo) {
        this.repo = repo;
    }

    public Movie create(Movie movie) {
        return repo.save(movie);
    }

    public List<Movie> findAll() {
        return repo.findAll();
    }

    public Movie update(Long id, Movie newData) {
        Movie m = repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie not found: " + id));

        m.setTitle(newData.getTitle());
        m.setGenre(newData.getGenre());
        m.setDuration(newData.getDuration());
        m.setRating(newData.getRating());
        m.setReleaseYear(newData.getReleaseYear());

        return repo.save(m);
    }

    public void delete(Long id) {
        if (!repo.existsById(id)) {
            throw new NotFoundException("Movie not found: " + id);
        }
        repo.deleteById(id);
    }

    public Movie getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new NotFoundException("Movie not found: " + id));
    }
}
