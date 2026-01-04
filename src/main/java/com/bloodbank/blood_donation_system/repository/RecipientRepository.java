package com.bloodbank.blood_donation_system.repository;

import com.bloodbank.blood_donation_system.entity.Recipient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecipientRepository extends JpaRepository<Recipient, Long> {
}
