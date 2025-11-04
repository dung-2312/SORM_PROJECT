package com.residence.management.api.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.residence.management.api.entity.Resident;
import com.residence.management.api.service.ResidentService;

@RestController
@RequestMapping("/api/residents")
public class ResidentController {

    // 1. Xóa @Autowired và thêm 'final'
    private final ResidentService residentService;

    // 2. Tạo hàm khởi tạo (constructor) để tiêm phụ thuộc
    public ResidentController(ResidentService residentService) {
        this.residentService = residentService;
    }

    @GetMapping
    public List<Resident> getAllResidents(@RequestParam(required = false) String email) {
        if (email != null && !email.isEmpty()) {
            return residentService.findByEmail(email);
        }
        return residentService.getAllResidents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Resident> getResidentById(@PathVariable Integer id) {
        return residentService.getResidentById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Resident> createResident(@RequestBody Resident resident) {
        Resident savedResident = residentService.saveResident(resident);
        return new ResponseEntity<>(savedResident, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Resident> updateResident(@PathVariable Integer id, @RequestBody Resident residentDetails) {
        return residentService.getResidentById(id)
                .map(existingResident -> {
                    existingResident.setFullName(residentDetails.getFullName());
                    existingResident.setDateOfBirth(residentDetails.getDateOfBirth());
                    existingResident.setGender(residentDetails.getGender());
                    existingResident.setPhone(residentDetails.getPhone());
                    existingResident.setEmail(residentDetails.getEmail());
                    existingResident.setRole(residentDetails.getRole());
                    existingResident.setIdNumber(residentDetails.getIdNumber());
                    Resident updatedResident = residentService.saveResident(existingResident);
                    return ResponseEntity.ok(updatedResident);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResident(@PathVariable Integer id) {
        if (residentService.getResidentById(id).isPresent()) {
            residentService.deleteResidentById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}