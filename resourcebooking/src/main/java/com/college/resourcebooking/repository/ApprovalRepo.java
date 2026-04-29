package com.college.resourcebooking.repository;

import com.college.resourcebooking.entity.Approval;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApprovalRepo extends JpaRepository<Approval, Long> {
}