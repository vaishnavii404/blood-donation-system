package com.bloodbank.blood_donation_system.service;

import com.bloodbank.blood_donation_system.entity.Recipient;
import com.bloodbank.blood_donation_system.repository.RecipientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipientService {

    private final RecipientRepository recipientRepository;

    public RecipientService(RecipientRepository recipientRepository) {
        this.recipientRepository = recipientRepository;
    }

    public Recipient registerRecipient(Recipient recipient) {
        return recipientRepository.save(recipient);
    }

    public List<Recipient> getAllRecipients() {
        return recipientRepository.findAll();
    }

    public Recipient getRecipientById(Long id) {
        return recipientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Recipient not found with ID: " + id));
    }

    public Recipient updateRecipient(Long id, Recipient updatedRecipient) {

        Recipient recipient = recipientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Recipient not found with ID: " + id));

        recipient.setName(updatedRecipient.getName());
        recipient.setAge(updatedRecipient.getAge());
        recipient.setGender(updatedRecipient.getGender());
        recipient.setBloodGroup(updatedRecipient.getBloodGroup());
        recipient.setHospitalName(updatedRecipient.getHospitalName());
        recipient.setPhone(updatedRecipient.getPhone());
        recipient.setUrgencyLevel(updatedRecipient.getUrgencyLevel());

        return recipientRepository.save(recipient);
    }

    public void deleteRecipient(Long id) {

        Recipient recipient = recipientRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Recipient not found with ID: " + id));

        recipientRepository.delete(recipient);
    }
}