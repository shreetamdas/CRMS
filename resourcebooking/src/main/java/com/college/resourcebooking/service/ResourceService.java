package com.college.resourcebooking.service;

import com.college.resourcebooking.entity.Resource;
import com.college.resourcebooking.repository.ResourceRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResourceService {

    @Autowired
    private ResourceRepo resourceRepo;

    // ✅ ADD RESOURCE
    public Resource addResource(Resource resource) {
        return resourceRepo.save(resource);
    }

    // ✅ GET ALL RESOURCES
    public List<Resource> getAllResources() {
        return resourceRepo.findAll();
    }

    // ✅ GET ONLY AVAILABLE RESOURCES (🔥 IMPORTANT FOR BOOKING DROPDOWN)
    public List<Resource> getAvailableResources() {
        return resourceRepo.findByAvailability("Available");
    }

    // ✅ GET RESOURCE BY ID
    public Resource getResourceById(String id) {
        return resourceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource not found with ID: " + id));
    }

    // ✅ UPDATE RESOURCE
    public Resource updateResource(String id, Resource updatedResource) {

        Resource existing = resourceRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Resource not found with ID: " + id));

        // Update fields
        existing.setResourceName(updatedResource.getResourceName());
        existing.setCapacity(updatedResource.getCapacity());
        existing.setAvailability(updatedResource.getAvailability());
        existing.setCategory(updatedResource.getCategory());
        existing.setLocation(updatedResource.getLocation());

        return resourceRepo.save(existing);
    }

    // ✅ SET RESOURCE AS BOOKED (🔥 USED WHEN ADMIN APPROVES)
    public void markResourceAsBooked(String resourceId) {

        Resource resource = resourceRepo.findById(resourceId)
                .orElseThrow(() -> new RuntimeException("Resource not found with ID: " + resourceId));

        resource.setAvailability("Booked");

        resourceRepo.save(resource);
    }

    // ✅ SET RESOURCE AS AVAILABLE (🔥 OPTIONAL - IF YOU ADD CANCEL FEATURE)
    public void markResourceAsAvailable(String resourceId) {

        Resource resource = resourceRepo.findById(resourceId)
                .orElseThrow(() -> new RuntimeException("Resource not found with ID: " + resourceId));

        resource.setAvailability("Available");

        resourceRepo.save(resource);
    }

    public void deleteResource(String id) {
        resourceRepo.deleteById(id);
    }
}