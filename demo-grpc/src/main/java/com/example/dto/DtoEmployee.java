package com.example.dto;

import java.time.Instant;
import java.util.List;
import java.util.Map;
public class DtoEmployee {

    private int id;

    private String name;

    private double salary;

    private List<DtoDepartment> departments;

    private Map<String,String> addressMap;

    private boolean isActive;

    private byte[] profilePicture;

    private Instant joinDate;

    public DtoEmployee() {
    }

    public DtoEmployee(String name, List<DtoDepartment> departments, Instant joinDate, byte[] profilePicture, boolean isActive, Map<String, String> addressMap, double salary) {
        this.name = name;
        this.departments = departments;
        this.joinDate = joinDate;
        this.profilePicture = profilePicture;
        this.isActive = isActive;
        this.addressMap = addressMap;
        this.salary = salary;
    }

    public DtoEmployee(int id, String name, List<DtoDepartment> departments, double salary, Map<String, String> addressMap, boolean isActive, Instant joinDate, byte[] profilePicture) {
        this.id = id;
        this.name = name;
        this.departments = departments;
        this.salary = salary;
        this.addressMap = addressMap;
        this.isActive = isActive;
        this.joinDate = joinDate;
        this.profilePicture = profilePicture;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Instant getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Instant joinDate) {
        this.joinDate = joinDate;
    }

    public byte[] getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(byte[] profilePicture) {
        this.profilePicture = profilePicture;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public List<DtoDepartment> getDepartments() {
        return departments;
    }

    public void setDepartments(List<DtoDepartment> departments) {
        this.departments = departments;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public Map<String, String> getAddressMap() {
        return addressMap;
    }

    public void setAddressMap(Map<String, String> addressMap) {
        this.addressMap = addressMap;
    }


}
