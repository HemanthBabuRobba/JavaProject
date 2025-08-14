package org.example.model;

import org.example.pricing.PricingStrategy;

import java.time.LocalDateTime;

public class Show {
    private final String id;

    private Movie movie;

    private LocalDateTime startTime;

    private LocalDateTime endTime;

    private Screen screen;

    private PricingStrategy pricingStrategy;

    private static final double BASE_PRICE = 50.0;

    public double getShowPrice(){
        return pricingStrategy.calculatePrice(BASE_PRICE);
    }

    public Show(Movie movie, LocalDateTime startTime, LocalDateTime endTime, Screen screen) {
        this.id = IDGenerator.generateID();
        this.movie = movie;
        this.startTime = startTime;
        this.endTime = endTime;
        this.screen = screen;
    }

    public String getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Screen getScreen() {
        return screen;
    }

    public void setScreen(Screen screen) {
        this.screen = screen;
    }
}


package org.example.model;

public class Show {
    private final String id;
    private Movie movie;
    private Screen screen;
    private LocalDateTime showTime;
    private double price;

    public Show(Movie movie, Screen screen, String showTime, double price) {
        this.id = IDGenerator.generateID();
        this.movie = movie;
        this.screen = screen;
        this.showTime = LocalDateTime.parse(showTime.replace(" ", "T"));
        this.price = price;
    }

    public String getId() { return id; }
    public Movie getMovie() { return movie; }
    public Screen getScreen() { return screen; }
    public LocalDateTime getShowTime() { return showTime; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
}
