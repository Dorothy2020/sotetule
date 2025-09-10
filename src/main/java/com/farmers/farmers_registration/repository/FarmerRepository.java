package com.farmers.farmers_registration.repository;


import com.farmers.farmers_registration.model.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FarmerRepository extends JpaRepository<Farmer, Long> {

        List<Farmer> findByGroupId(Long groupId);


}
