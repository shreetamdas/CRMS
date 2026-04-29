package com.college.resourcebooking.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resource")
public class Resource {

    @Id
    private String resourceId;

    private String resourceName;

//    private String visibility;
// values: "ALL", "FACULTY_ONLY"

    private String location;
    private int capacity;

    private String availability;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private ResourceCategory category;

    public Resource() {}


    public String getResourceId() { return resourceId; }
    public void setResourceId(String resourceId) { this.resourceId = resourceId; }

    public String getResourceName() { return resourceName; }
    public void setResourceName(String resourceName) { this.resourceName = resourceName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }

    public String getAvailability() { return availability; }
    public void setAvailability(String availability) { this.availability = availability; }

    public ResourceCategory getCategory() { return category; }
    public void setCategory(ResourceCategory category) { this.category = category; }

//    public String getVisibility() { return visibility; }
//    public void setVisibility(String visibility) { this.visibility = visibility; }
}