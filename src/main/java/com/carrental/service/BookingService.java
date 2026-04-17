package com.carrental.service;

import com.carrental.dto.BookingRequestDTO;
import com.carrental.entity.Booking;

import java.util.List;

public interface BookingService {

    Booking bookCar(BookingRequestDTO request);

    List<Booking> getBookingsByUser(Long userId);

    List<Booking> getAllBookings();
    
    void payBooking(Long bookingId, String email); 
	void cancelBooking1(Long bookingId, String email);
}
