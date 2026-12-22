
package com.airline.booking.controller;

import com.airline.booking.model.Booking;
import com.airline.booking.service.AirlineBookingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;

@RestController
public class AirlineBookingController {

    private final AirlineBookingService airlineBookingService;

    public AirlineBookingController( AirlineBookingService airlineBookingService) {
        this.airlineBookingService = airlineBookingService;
    }

    @GetMapping("/api/health")
    public String healthCheck() {
        return "Airline Booking Application is UP";
    }

    @GetMapping("/api/booking/details/{bookingId}")
    public ResponseEntity<Booking> bookingDetails(@PathVariable int bookingId) {

    Booking booking = airlineBookingService.getBookingDetails(bookingId);

    if (booking == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(booking);
    }

    @PostMapping("/api/booking")
    public Booking createBooking(@RequestBody Booking booking) {
        return airlineBookingService.createBooking(booking);
    }

    @PutMapping("/api/booking/{bookingId}")
    public ResponseEntity<Booking> updateBooking(
        @PathVariable int bookingId,
        @RequestBody Booking booking) {

    Booking updatedBooking =
            airlineBookingService.updateBooking(bookingId, booking);

    if (updatedBooking == null) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok(updatedBooking);
    }

    @DeleteMapping("/api/booking/{bookingId}")
    public ResponseEntity<String> cancelBooking(@PathVariable int bookingId) {

    boolean deleted = airlineBookingService.deleteBooking(bookingId);

    if (!deleted) {
        return ResponseEntity.notFound().build();
    }

    return ResponseEntity.ok("Booking " + bookingId + " deleted successfully");
    }
}

