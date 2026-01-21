package com.example.movietickets.movie;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "title is required")
    private String title;

    @NotBlank(message = "genre is required")
    private String genre;

    @Min(value = 1, message = "duration must be >= 1 minute")
    private int duration; // minutes

    @DecimalMin(value = "0.0", message = "rating must be between 0 and 10")
    @DecimalMax(value = "10.0", message = "rating must be between 0 and 10")
    private double rating;

    @Min(value = 1888, message = "release_year looks too small")
    @Max(value = 2100, message = "release_year looks too big")
    private int releaseYear;

    public Movie() {}

    public Movie(String title, String genre, int duration, double rating, int releaseYear) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.rating = rating;
        this.releaseYear = releaseYear;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getGenre() { return genre; }
    public int getDuration() { return duration; }
    public double getRating() { return rating; }
    public int getReleaseYear() { return releaseYear; }

    public void setTitle(String title) { this.title = title; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setDuration(int duration) { this.duration = duration; }
    public void setRating(double rating) { this.rating = rating; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
}
