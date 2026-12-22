
package com.airline.booking.service;

import com.airline.booking.model.Booking;
import com.airline.booking.repository.BookingRepository;
import org.springframework.stereotype.Service;

@Service
public class AirlineBookingService {

    private final BookingRepository bookingRepository;

    public AirlineBookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public Booking getBookingDetails(int bookingId) {
        return bookingRepository.findById(bookingId).orElse(null);
    }

    public Booking createBooking(Booking booking) {
        return bookingRepository.save(booking);
    }
    public Booking updateBooking(int bookingId, Booking updatedBooking) {

    Booking existingBooking = bookingRepository.findById(bookingId).orElse(null);

    if (existingBooking == null) {
        return null;
    }

    existingBooking.setPassengerName(updatedBooking.getPassengerName());
    existingBooking.setFlightNumber(updatedBooking.getFlightNumber());
    existingBooking.setSeatNumber(updatedBooking.getSeatNumber());
    existingBooking.setStatus(updatedBooking.getStatus());

    return bookingRepository.save(existingBooking);
    }
    public boolean deleteBooking(int bookingId) {

    Booking existingBooking =
            bookingRepository.findById(bookingId).orElse(null);

    if (existingBooking == null) {
        return false;
    }

    bookingRepository.delete(existingBooking);

    return true;
    }
}

