package com.bloodbank.blood_donation_system.repository;

import com.bloodbank.blood_donation_system.entity.Donor;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DonorRepository extends JpaRepository<Donor, Long> {

    List<Donor> findByBloodGroup(String bloodGroup);
}

