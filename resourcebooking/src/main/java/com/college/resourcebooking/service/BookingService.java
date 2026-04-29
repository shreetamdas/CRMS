package com.college.resourcebooking.service;

import com.college.resourcebooking.entity.*;
import com.college.resourcebooking.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
public class BookingService {

    @Autowired
    private BookingRepo bookingRepo;

    @Autowired
    private ResourceRepo resourceRepo;

    @Autowired
    private ApprovalRepo approvalRepo;

    @Autowired
    private ResourceService resourceService;

    @Autowired
    private UsersRepo usersRepo;

    // ✅ TIME OVERLAP CHECK
    private boolean isOverlapping(String start1, String end1, String start2, String end2) {
        LocalTime s1 = LocalTime.parse(start1);
        LocalTime e1 = LocalTime.parse(end1);
        LocalTime s2 = LocalTime.parse(start2);
        LocalTime e2 = LocalTime.parse(end2);

        return !(e1.isBefore(s2) || s1.isAfter(e2));
    }

    // ✅ CREATE BOOKING
    public Booking createBooking(Booking booking) {

        if (booking.getUserEmail() == null || booking.getUserEmail().isEmpty()) {
            throw new RuntimeException("User email is required");
        }

        if (booking.getResource() == null || booking.getResource().getResourceId() == null) {
            throw new RuntimeException("Resource is required");
        }

        if (booking.getReason() == null || booking.getReason().length() < 10) {
            throw new RuntimeException("Reason must be at least 10 characters");
        }

        if (booking.getReason().length() > 300) {
            throw new RuntimeException("Reason too long");
        }

//        Resource resource = resourceRepo.findById(booking.getResource().getResourceId())
//                .orElseThrow(() -> new RuntimeException("Resource not found"));
//
//        booking.setResource(resource);
//        booking.setStatus("Pending");


        Resource resource = resourceRepo.findById(booking.getResource().getResourceId())
                .orElseThrow(() -> new RuntimeException("Resource not found"));

        booking.setResource(resource);

// 🔥 FETCH USER
        Users user = usersRepo.findByEmail(booking.getUserEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

// 🔥 CHECK CATEGORY
        String categoryId = resource.getCategory().getCategoryId();

        if (categoryId.equals("C6") && user.getRole().toString().equals("STUDENT")) {
            throw new RuntimeException("Only faculty can book Faculty Only resources");
        }

        booking.setStatus("Pending");


        if (booking.getBookingDate() == null) {
            booking.setBookingDate(LocalDate.now());
        }

        if (booking.getBookingDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Booking date cannot be in the past");
        }

        if (booking.getStartTime() == null || booking.getEndTime() == null) {
            throw new RuntimeException("Start time and End time are required");
        }

        LocalTime startTime;
        LocalTime endTime;

        try {
            startTime = LocalTime.parse(booking.getStartTime());
            endTime = LocalTime.parse(booking.getEndTime());
        } catch (Exception e) {
            throw new RuntimeException("Invalid time format. Use HH:mm");
        }

        if (startTime.equals(endTime)) {
            throw new RuntimeException("Start time and End time cannot be same");
        }

        if (endTime.isBefore(startTime)) {
            throw new RuntimeException("End time must be after Start time");
        }

        if (booking.getBookingDate().isEqual(LocalDate.now())) {
            if (startTime.isBefore(LocalTime.now())) {
                throw new RuntimeException("Start time cannot be in the past");
            }
        }

        return bookingRepo.save(booking);
    }

    // ✅ ADMIN VIEW
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    }

    // ✅ USER BOOKINGS
    public List<Booking> getUserBookings(String email) {
        if (email == null || email.isEmpty()) {
            throw new RuntimeException("Email is required");
        }
        return bookingRepo.findByUserEmail(email);
    }

    // 🔥 ✅ NEW METHOD FOR REPORT (DATE RANGE)
    public List<Booking> getBookingsByDateRange(LocalDate startDate, LocalDate endDate) {

        if (startDate == null || endDate == null) {
            throw new RuntimeException("Start date and End date are required");
        }

        if (endDate.isBefore(startDate)) {
            throw new RuntimeException("End date cannot be before Start date");
        }

        return bookingRepo.findByBookingDateBetween(startDate, endDate);
    }

    // 🔥 ✅ APPROVE BOOKING WITH AUTO-REJECT + MARK RESOURCE
    public Booking approveBooking(Long id) {

        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus("Approved");

        resourceService.markResourceAsBooked(
                booking.getResource().getResourceId()
        );

        Resource resource = booking.getResource();

        List<Booking> bookings = bookingRepo
                .findByResource_ResourceIdAndBookingDate(
                        resource.getResourceId(),
                        booking.getBookingDate()
                );

        for (Booking b : bookings) {

            if (b.getBookingId().equals(booking.getBookingId())) continue;

            if (!b.getStatus().equals("Pending")) continue;

            if (isOverlapping(
                    booking.getStartTime(),
                    booking.getEndTime(),
                    b.getStartTime(),
                    b.getEndTime()
            )) {

                b.setStatus("Rejected");

                Approval rejection = new Approval();
                rejection.setBooking(b);
                rejection.setAdminEmail("admin@gmail.com");
                rejection.setApprovalStatus("Rejected");
                rejection.setApprovalDate(LocalDate.now());

                approvalRepo.save(rejection);
                bookingRepo.save(b);
            }
        }

        Approval approval = new Approval();
        approval.setBooking(booking);
        approval.setAdminEmail("admin@gmail.com");
        approval.setApprovalStatus("Approved");
        approval.setApprovalDate(LocalDate.now());

        approvalRepo.save(approval);

        return bookingRepo.save(booking);
    }

    // ✅ REJECT BOOKING
    public Booking rejectBooking(Long id) {

        Booking booking = bookingRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        booking.setStatus("Rejected");

        Approval approval = new Approval();
        approval.setBooking(booking);
        approval.setAdminEmail("admin@gmail.com");
        approval.setApprovalStatus("Rejected");
        approval.setApprovalDate(LocalDate.now());

        approvalRepo.save(approval);

        return bookingRepo.save(booking);
    }

    // 🔥 ✅ AUTO RELEASE EXPIRED BOOKINGS
    public void releaseExpiredBookings() {

        List<Booking> bookings = bookingRepo.findAll();
        LocalDate today = LocalDate.now();
        LocalTime now = LocalTime.now();

        for (Booking booking : bookings) {

            if (!booking.getStatus().equals("Approved")) continue;

            if (booking.getBookingDate().isAfter(today)) continue;

            LocalTime endTime = LocalTime.parse(booking.getEndTime());

            if (booking.getBookingDate().isBefore(today) || endTime.isBefore(now)) {

                Resource resource = booking.getResource();
                resource.setAvailability("Available");
                resourceRepo.save(resource);
            }
        }
    }
}