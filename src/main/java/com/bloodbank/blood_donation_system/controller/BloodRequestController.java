package com.bloodbank.blood_donation_system.controller;

import com.bloodbank.blood_donation_system.entity.BloodRequest;
import com.bloodbank.blood_donation_system.service.BloodRequestService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/requests")
public class BloodRequestController {

    private final BloodRequestService bloodRequestService;

    public BloodRequestController(BloodRequestService bloodRequestService) {
        this.bloodRequestService = bloodRequestService;
    }

    @PostMapping("/create/{recipientId}")
    public BloodRequest createRequest(@PathVariable Long recipientId,
                                    @RequestBody BloodRequest request) {
        return bloodRequestService.createRequest(recipientId, request);
    }

    @PutMapping("/assign/{requestId}/{donorId}")
    public BloodRequest assignDonor(@PathVariable Long requestId,
                                    @PathVariable Long donorId) {
        return bloodRequestService.assignDonor(requestId, donorId);
    }

    @GetMapping
    public List<BloodRequest> getAllRequests() {
        return bloodRequestService.getAllRequests();
    }

    @GetMapping("/{id}")
    public BloodRequest getRequestById(@PathVariable Long id) {
        return bloodRequestService.getRequestById(id);
    }

    @PutMapping("/{id}")
    public BloodRequest updateRequest(@PathVariable Long id, @RequestBody BloodRequest request) {
        return bloodRequestService.updateRequest(id, request);
    }

    @DeleteMapping("/{id}")
    public String deleteRequest(@PathVariable Long id) {
        bloodRequestService.deleteRequest(id);
        return "Blood request deleted successfully.";
    }

    @GetMapping("/pending")
    public List<BloodRequest> getPendingRequests() {
        return bloodRequestService.getPendingRequests();
    }
}