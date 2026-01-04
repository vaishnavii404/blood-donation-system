package com.bloodbank.blood_donation_system.repository;

import com.bloodbank.blood_donation_system.entity.BloodRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BloodRequestRepository extends JpaRepository<BloodRequest, Long> {

    List<BloodRequest> findByStatus(String status);
}
