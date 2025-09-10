package com.farmers.farmers_registration.controller;

import com.farmers.farmers_registration.dto.GroupDto;
import com.farmers.farmers_registration.dto.JwtResponse;
import com.farmers.farmers_registration.dto.LoginRequest;
import com.farmers.farmers_registration.model.Group;
import com.farmers.farmers_registration.repository.FarmerRepository;
import com.farmers.farmers_registration.repository.GroupRepository;
import com.farmers.farmers_registration.security.JwtUtil;
import com.farmers.farmers_registration.service.GroupService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.Authentication;

import java.util.Optional;

@RestController
@RequestMapping("/api/groups")
@CrossOrigin(origins = "*")
public class GroupController {
    @Autowired private GroupService groupService;
    @Autowired private JwtUtil jwtUtil;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired
    private GroupRepository groupRepository;

    @Autowired
    private FarmerRepository farmerRepository;

    @PostMapping
    public GroupDto registerGroup(@RequestBody GroupDto dto) {
        return groupService.saveGroup(dto);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        var opt = groupService.findByGroupName(req.getGroupName());
        if (opt.isEmpty() || !passwordEncoder.matches(req.getPassword(), opt.get().getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
        }
        String token = jwtUtil.generateToken(opt.get().getGroupName());
        return ResponseEntity.ok(new JwtResponse(token));
    }

    @GetMapping("/me")
    public ResponseEntity<GroupDto> getCurrentGroup() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<Group> groupOpt = groupRepository.findByGroupName(username);

        if (groupOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        Group group = groupOpt.get();

        group.setFarmers(farmerRepository.findByGroupId(group.getId()));

        return ResponseEntity.ok(groupService.mapToDto(group));
    }

    @PutMapping
    public ResponseEntity<?> updateGroup(@RequestBody GroupDto updatedGroup, Authentication authentication) {
        String currentGroupName = authentication.getName();
        Optional<Group> optGroup = groupService.findByGroupName(currentGroupName);

        if (optGroup.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Group not found");
        }

        Group existing = optGroup.get();

        existing.setEmail(updatedGroup.getEmail());
        existing.setPhone(updatedGroup.getPhone());
        existing.setLocation(updatedGroup.getLocation());
        existing.setProduct(updatedGroup.getProduct());


        groupService.save(existing);
        return ResponseEntity.ok("Group updated successfully");
    }


}
