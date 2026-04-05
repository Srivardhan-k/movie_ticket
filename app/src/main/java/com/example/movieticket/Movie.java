package com.example.movieticket;

import java.io.Serializable;

public class Movie implements Serializable {
    private int id;
    private String title;
    private String rating;
    private String duration;
    private String description;
    private String cast;
    private String imageUrl;

    public Movie(int id, String title, String rating, String duration, String description, String cast, String imageUrl) {
        this.id = id;
        this.title = title;
        this.rating = rating;
        this.duration = duration;
        this.description = description;
        this.cast = cast;
        this.imageUrl = imageUrl;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getRating() { return rating; }
    public String getDuration() { return duration; }
    public String getDescription() { return description; }
    public String getCast() { return cast; }
    public String getImageUrl() { return imageUrl; }
}
