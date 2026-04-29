package com.college.resourcebooking.repository;

import com.college.resourcebooking.entity.Resource;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ResourceRepo extends JpaRepository<Resource, String> {
    List<Resource> findByAvailability(String availability);
}