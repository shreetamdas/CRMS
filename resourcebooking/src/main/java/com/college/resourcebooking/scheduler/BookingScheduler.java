package com.college.resourcebooking.scheduler;

import com.college.resourcebooking.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class BookingScheduler {

    @Autowired
    private BookingService bookingService;

    // Runs every 1 minute
    @Scheduled(fixedRate = 60000)
    public void autoReleaseResources() {
        bookingService.releaseExpiredBookings();
    }
}