package com.steamdb.model;

public class Game {
    private Long id;
    private String title;
    private String genre;
    private double hoursPlayed;

    public Game() {
    }

    public Game(Long id, String title, String genre, double hoursPlayed) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.hoursPlayed = hoursPlayed;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGenre() {
        return genre;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public double getHoursPlayed() {
        return hoursPlayed;
    }

    public void setHoursPlayed(double hoursPlayed) {
        this.hoursPlayed = hoursPlayed;
    }

    @Override
    public String toString() {
        return "Game{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", genre='" + genre + '\'' +
                ", hoursPlayed=" + hoursPlayed +
                '}';
    }
}
