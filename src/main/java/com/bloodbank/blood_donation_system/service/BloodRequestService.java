package com.bloodbank.blood_donation_system.service;

import com.bloodbank.blood_donation_system.entity.BloodRequest;
import com.bloodbank.blood_donation_system.entity.Donor;
import com.bloodbank.blood_donation_system.entity.Recipient;
import com.bloodbank.blood_donation_system.repository.BloodRequestRepository;
import com.bloodbank.blood_donation_system.repository.DonorRepository;
import com.bloodbank.blood_donation_system.repository.RecipientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BloodRequestService {

    private final BloodRequestRepository bloodRequestRepository;
    private final DonorRepository donorRepository;
    private final RecipientRepository recipientRepository;

    public BloodRequestService(
            BloodRequestRepository bloodRequestRepository,
            DonorRepository donorRepository,
            RecipientRepository recipientRepository) {

        this.bloodRequestRepository = bloodRequestRepository;
        this.donorRepository = donorRepository;
        this.recipientRepository = recipientRepository;
    }

    public BloodRequest createRequest(Long recipientId, BloodRequest request) {

        Recipient recipient = recipientRepository.findById(recipientId)
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        request.setRecipient(recipient);
        request.setStatus("PENDING");

        return bloodRequestRepository.save(request);
    }

    public BloodRequest assignDonor(Long requestId, Long donorId) {

        BloodRequest request = bloodRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        request.setDonor(donor);
        request.setStatus("APPROVED");

        return bloodRequestRepository.save(request);
    }

    public List<BloodRequest> getAllRequests() {
        return bloodRequestRepository.findAll();
    }

    public BloodRequest getRequestById(Long id) {

        return bloodRequestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request not found with ID: " + id));
    }

    public BloodRequest updateRequest(Long id, BloodRequest updatedRequest) {

        BloodRequest request = bloodRequestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request not found with ID: " + id));

        request.setBloodGroup(updatedRequest.getBloodGroup());
        request.setUnitsRequired(updatedRequest.getUnitsRequired());
        request.setStatus(updatedRequest.getStatus());

        if (updatedRequest.getRecipient() != null) {
            request.setRecipient(updatedRequest.getRecipient());
        }

        if (updatedRequest.getDonor() != null) {
            request.setDonor(updatedRequest.getDonor());
        }

        return bloodRequestRepository.save(request);
    }

    public void deleteRequest(Long id) {

        BloodRequest request = bloodRequestRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Request not found with ID: " + id));

        bloodRequestRepository.delete(request);
    }

    public List<BloodRequest> getPendingRequests() {
        return bloodRequestRepository.findByStatus("PENDING");
    }
}