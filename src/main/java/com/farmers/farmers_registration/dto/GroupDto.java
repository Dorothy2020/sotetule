package com.farmers.farmers_registration.dto;

import java.util.List;

public class GroupDto {
    private String groupName;
    private String email;
    private String phone;
    private List<FarmerDto> farmers;
    private String product;
    private String location;
    private String password;
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<FarmerDto> getFarmers() {
        return farmers;
    }

    public void setFarmers(List<FarmerDto> farmers) {
        this.farmers = farmers;
    }

    public String getProduct() {
        return product;
    }

    public void setProduct(String product) {
        this.product = product;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
