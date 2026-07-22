package com.bloodbank.blood_donation_system.service;

import com.bloodbank.blood_donation_system.entity.Donor;
import com.bloodbank.blood_donation_system.repository.DonorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DonorService {

    private final DonorRepository donorRepository;

    public DonorService(DonorRepository donorRepository) {
        this.donorRepository = donorRepository;
    }

    public Donor registerDonor(Donor donor) {
        donor.setEligible(true);
        return donorRepository.save(donor);
    }

    public List<Donor> getAllDonors() {
        return donorRepository.findAll();
    }

    public Donor getDonorById(Long id) {
        return donorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor not found with ID: " + id));
    }

    public Donor updateDonor(Long id, Donor updatedDonor) {

        Donor donor = donorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor not found with ID: " + id));

        donor.setName(updatedDonor.getName());
        donor.setAge(updatedDonor.getAge());
        donor.setGender(updatedDonor.getGender());
        donor.setBloodGroup(updatedDonor.getBloodGroup());
        donor.setPhone(updatedDonor.getPhone());
        donor.setEmail(updatedDonor.getEmail());
        donor.setAddress(updatedDonor.getAddress());
        donor.setLastDonationDate(updatedDonor.getLastDonationDate());
        donor.setEligible(updatedDonor.isEligible());

        return donorRepository.save(donor);
    }

    public void deleteDonor(Long id) {

        Donor donor = donorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Donor not found with ID: " + id));

        donorRepository.delete(donor);
    }

    public List<Donor> getDonorsByBloodGroup(String bloodGroup) {
        return donorRepository.findByBloodGroup(bloodGroup);
    }
}