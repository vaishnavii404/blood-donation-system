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

    @GetMapping("/pending")
    public List<BloodRequest> getPendingRequests() {
        return bloodRequestService.getPendingRequests();
    }
}
