package org.example.model;

import org.example.decfilter.GenreFilter;
import org.example.decfilter.PriceFilter;
import org.example.decfilter.ShowFilter;
import org.example.filter.FilterManager;
import org.example.filter.MovieFilter;
import org.example.filter.MultiplexFilter;
import org.example.payment.EmailNotificationObserver;
import org.example.payment.PaymentStrategy;
import org.example.payment.PaymentStrategyFactory;
import org.example.payment.SmsNotificationObserver;
import org.example.service.PaymentService;
import org.example.sorter.ShowManager;
import org.example.sorter.PriceSortStrategy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Create sample data
        Movie movie1 = new Movie("Avengers", "English", "Action", "2024-01-20", 180);
        Movie movie2 = new Movie("Inception", "English", "Sci-Fi", "2024-01-20", 150);

        Multiplex multiplex1 = new Multiplex("PVR", "City Mall", "New York");
        Screen screen1 = new Screen("Screen 1", multiplex1, 100);
        
        // Create shows
        Show show1 = new Show(movie1, screen1, "2024-01-20 14:00", 15.0);
        Show show2 = new Show(movie2, screen1, "2024-01-20 18:00", 12.0);
        List<Show> allShows = Arrays.asList(show1, show2);

        // Demonstrate filtering
        FilterManager filterManager = new FilterManager();
        filterManager.setFilter(new MovieFilter("Avengers"));
        List<Show> filteredShows = filterManager.applyFilters(allShows);

        // Demonstrate sorting
        ShowManager showManager = new ShowManager(new PriceSortStrategy());
        List<Show> sortedShows = showManager.getSortShows(filteredShows);

        // Create a booking
        User user = new User("John Doe", "john@example.com", "1234567890");
        Show selectedShow = sortedShows.get(0);
        List<Seat> selectedSeats = Arrays.asList(
            new Seat("A1", SeatType.PREMIUM),
            new Seat("A2", SeatType.PREMIUM)
        );
        
        double totalAmount = selectedShow.getPrice() * selectedSeats.size();
        Booking booking = new Booking(user, selectedShow, selectedSeats, totalAmount);

        // Setup payment service
        PaymentService paymentService = PaymentService.getInstance();
        paymentService.addObservers(new EmailNotificationObserver());
        paymentService.addObservers(new SmsNotificationObserver());
        
        PaymentStrategy paymentStrategy = PaymentStrategyFactory.getPaymentStrategy(PaymentMethod.CREDIT_CARD);
        paymentService.setPaymentStrategy(paymentStrategy);
        
        // Process payment
        Payment payment = paymentService.processServicePayment(totalAmount);
        booking.setPayment(payment);
        booking.setBookingStatus(BookingStatus.CONFIRMED);

        // Print booking details
        System.out.println("Booking Confirmed!");
        System.out.println("Booking ID: " + booking.getId());
        System.out.println("Movie: " + booking.getShow().getMovie().getTitle());
        System.out.println("Amount Paid: $" + booking.getTotalAmount());
        System.out.println("Status: " + booking.getBookingStatus());
    }
}