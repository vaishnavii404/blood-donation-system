package com.bloodbank.blood_donation_system.controller;

import com.bloodbank.blood_donation_system.entity.Recipient;
import com.bloodbank.blood_donation_system.service.RecipientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recipients")
public class RecipientController {

    private final RecipientService recipientService;

    public RecipientController(RecipientService recipientService) {
        this.recipientService = recipientService;
    }

    @PostMapping("/register")
    public Recipient registerRecipient(@RequestBody Recipient recipient) {
        return recipientService.registerRecipient(recipient);
    }

    @GetMapping
    public List<Recipient> getAllRecipients() {
        return recipientService.getAllRecipients();
    }
}
