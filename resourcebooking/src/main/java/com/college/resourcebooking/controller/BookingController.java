package com.college.resourcebooking.controller;

import com.college.resourcebooking.entity.Booking;
import com.college.resourcebooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin
public class BookingController {

    @Autowired
    private BookingService bookingService;

    // CREATE
    @PostMapping("/create")
    public Booking create(@RequestBody Booking booking) {
        return bookingService.createBooking(booking);
    }

    // ADMIN VIEW
    @GetMapping("/all")
    public List<Booking> getAll() {
        return bookingService.getAllBookings();
    }

    // USER VIEW
    @GetMapping("/my/{email}")
    public List<Booking> myBookings(@PathVariable String email) {
        return bookingService.getUserBookings(email);
    }

    // APPROVE
    @PutMapping("/approve/{id}")
    public Booking approve(@PathVariable Long id) {
        return bookingService.approveBooking(id);
    }

    // REJECT
    @PutMapping("/reject/{id}")
    public Booking reject(@PathVariable Long id) {
        return bookingService.rejectBooking(id);
    }

    @GetMapping("/report")
    public List<Booking> getReport(
            @RequestParam String startDate,
            @RequestParam String endDate
    ) {
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);

        return bookingService.getBookingsByDateRange(start, end);
    }
}