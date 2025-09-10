package com.farmers.farmers_registration.service;

import com.farmers.farmers_registration.dto.FarmerDto;
import com.farmers.farmers_registration.dto.GroupDto;
import com.farmers.farmers_registration.model.Farmer;
import com.farmers.farmers_registration.model.Group;
import com.farmers.farmers_registration.repository.GroupRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class GroupService {
    @Autowired private GroupRepository groupRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    public GroupDto saveGroup(GroupDto dto) {
        Group g = new Group();
        g.setGroupName(dto.getGroupName());
        g.setEmail(dto.getEmail());
        g.setPhone(dto.getPhone());
        g.setProduct(dto.getProduct());
        g.setLocation(dto.getLocation());
        g.setPassword(passwordEncoder.encode(dto.getPassword()));

        if (dto.getFarmers() != null) {
            List<Farmer> farmers = dto.getFarmers().stream().map(fdto -> {
                Farmer f = new Farmer();
                f.setName(fdto.getName());
                f.setGroup(g);
                return f;
            }).collect(Collectors.toList());
            g.setFarmers(farmers);
        }

        Group saved = groupRepository.save(g);

        GroupDto out = new GroupDto();
        out.setGroupName(saved.getGroupName());
        out.setEmail(saved.getEmail());
        out.setPhone(saved.getPhone());
        out.setProduct(saved.getProduct());
        out.setLocation(saved.getLocation());
        out.setId(saved.getId());
        out.setFarmers(saved.getFarmers().stream().map(f -> {
            FarmerDto fd = new FarmerDto();
            fd.setId(f.getId());
            fd.setName(f.getName());
            return fd;
        }).collect(Collectors.toList()));
        out.setPassword(null);

        return out;
    }
    public GroupDto mapToDto(Group group) {
        GroupDto dto = new GroupDto();
        dto.setGroupName(group.getGroupName());
        dto.setEmail(group.getEmail());
        dto.setPhone(group.getPhone());
        dto.setProduct(group.getProduct());
        dto.setLocation(group.getLocation());
        dto.setId(group.getId());


        if (group.getFarmers() != null) {
            List<FarmerDto> farmers = group.getFarmers().stream().map(farmer -> {
                FarmerDto fdto = new FarmerDto();
                fdto.setId(farmer.getId());
                fdto.setName(farmer.getName());
                return fdto;
            }).collect(Collectors.toList());
            dto.setFarmers(farmers);
        }


        dto.setPassword(null);

        return dto;
    }


    public Optional<Group> findByGroupName(String name) {
        return groupRepository.findByGroupName(name);
    }

    public Group save(Group group) {
        return groupRepository.save(group);
    }

}



