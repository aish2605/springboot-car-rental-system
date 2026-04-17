package com.carrental.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carrental.dto.BookingRequestDTO;
import com.carrental.entity.Booking;
import com.carrental.entity.User;
import com.carrental.repository.BookingRepository;
import com.carrental.repository.UserRepository;
import com.carrental.service.BookingService;
@RestController
@RequestMapping("/bookings")
@CrossOrigin(origins = "http://localhost:3000")
public class BookingController {

    @Autowired
    private BookingService bookingService;

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private BookingRepository bookingRepository;

    @PostMapping("/book")
    public Booking bookCar(@RequestBody BookingRequestDTO request,
                           Authentication auth) {

     
        String email = auth.getName();

       
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

       
        request.setUserId(user.getId());

        return bookingService.bookCar(request);
    }

   
    @GetMapping("/user")
    public List<Booking> myBookings(Authentication auth) {

        String email = auth.getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingService.getBookingsByUser(user.getId());
    }

  
    @GetMapping("/all")
    public List<Booking> allBookings() {
        return bookingService.getAllBookings();
    }
    @DeleteMapping("/cancel/{id}")
    public String cancelBooking(
            @PathVariable Long id,
            Authentication auth
    ) {
        bookingService.cancelBooking1(id, auth.getName());
        return "Booking cancelled successfully";
    }
    @PostMapping("/pay/{bookingId}")
    public String payBooking(@PathVariable Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setPaymentStatus("PAID");
        bookingRepository.save(booking);

        return "Payment successful";
    }

}
