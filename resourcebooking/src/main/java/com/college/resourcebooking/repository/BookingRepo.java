package com.college.resourcebooking.repository;

import com.college.resourcebooking.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepo extends JpaRepository<Booking, Long> {
    List<Booking> findByUserEmail(String userEmail);
    List<Booking> findByResource_ResourceIdAndBookingDate(String resourceId, LocalDate bookingDate);
    // ✅ NEW
    List<Booking> findByBookingDateBetween(LocalDate startDate, LocalDate endDate);
}
