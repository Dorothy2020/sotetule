package com.farmers.farmers_registration.service;

import com.farmers.farmers_registration.model.Farmer;
import com.farmers.farmers_registration.model.Group;
import com.farmers.farmers_registration.repository.FarmerRepository;
import com.farmers.farmers_registration.repository.GroupRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FarmerService {

    @Autowired private FarmerRepository farmerRepository;
    @Autowired private GroupRepository groupRepository;

    @Transactional
    public Farmer addFarmer(Farmer farmer) {
        if (farmer.getGroup() == null || farmer.getGroup().getId() == null) {
            throw new IllegalArgumentException("Farmer must be associated with a valid group");
        }

        Group group = groupRepository.findById(farmer.getGroup().getId())
                .orElseThrow(() -> new IllegalArgumentException("Group not found"));

        farmer.setGroup(group);
        return farmerRepository.save(farmer);
    }

    @Transactional
    public void deleteFarmer(Long id) {
        if (!farmerRepository.existsById(id)) {
            throw new IllegalArgumentException("Farmer not found");
        }
        farmerRepository.deleteById(id);
    }
}

