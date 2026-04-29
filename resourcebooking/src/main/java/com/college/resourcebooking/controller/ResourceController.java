package com.college.resourcebooking.controller;

import com.college.resourcebooking.entity.Resource;
import com.college.resourcebooking.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    // ✅ CREATE RESOURCE
    @PostMapping("/add")
    public Resource addResource(@RequestBody Resource resource) {
        return resourceService.addResource(resource);
    }

    // ✅ GET ALL RESOURCES
    @GetMapping("/all")
    public List<Resource> getAllResources() {
        return resourceService.getAllResources();
    }

    // ✅ GET ONLY AVAILABLE RESOURCES (🔥 USED IN STUDENT BOOKING DROPDOWN)
    @GetMapping("/available")
    public List<Resource> getAvailableResources() {
        return resourceService.getAvailableResources();
    }

    // ✅ GET RESOURCE BY ID (USED IN DETAILS PAGE)
    @GetMapping("/{id}")
    public Resource getResourceById(@PathVariable String id) {
        return resourceService.getResourceById(id);
    }

    // ✅ UPDATE RESOURCE (USED IN ADMIN EDIT)
    @PutMapping("/update/{id}")
    public Resource updateResource(@PathVariable String id, @RequestBody Resource resource) {
        return resourceService.updateResource(id, resource);
    }

    // ✅ DELETE RESOURCE (🔥 OPTIONAL BUT IMPORTANT)
    @DeleteMapping("/delete/{id}")
    public String deleteResource(@PathVariable String id) {
        resourceService.deleteResource(id);
        return "Resource deleted successfully";
    }
}