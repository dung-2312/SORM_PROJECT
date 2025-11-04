package com.residence.management.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.residence.management.api.entity.Resident;
import com.residence.management.api.repository.ResidentRepository;

@Service
public class ResidentService {

    @Autowired
    private ResidentRepository residentRepository;

    public List<Resident> getAllResidents() {
        return residentRepository.findAll();
    }

    public Optional<Resident> getResidentById(Integer id) {
        return residentRepository.findById(id);
    }

    public Resident saveResident(Resident resident) {
        // Ví dụ logic: kiểm tra email hoặc IDNumber đã tồn tại chưa
        if(residentRepository.findByEmail(resident.getEmail()).isPresent() && resident.getId() == null) {
            throw new IllegalStateException("Email đã được sử dụng.");
        }
        if(residentRepository.findByIdNumber(resident.getIdNumber()).isPresent() && resident.getId() == null) {
            throw new IllegalStateException("Số CCCD đã được sử dụng.");
        }
        return residentRepository.save(resident);
    }

    public void deleteResidentById(Integer id) {
        residentRepository.deleteById(id);
    }

    public List<Resident> findByEmail(String email) {
        return residentRepository.findByEmailList(email);
    }
}