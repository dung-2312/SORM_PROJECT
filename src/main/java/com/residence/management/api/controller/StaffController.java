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
import org.springframework.web.bind.annotation.RestController;

import com.residence.management.api.entity.Staff;
import com.residence.management.api.service.StaffService;

@RestController
@RequestMapping("/api/staff")
public class StaffController {

    // 1. Xóa @Autowired ở đây và thêm 'final'
    private final StaffService staffService;

    // 2. Tạo hàm khởi tạo (constructor) để tiêm phụ thuộc
    // @Autowired ở đây là không bắt buộc với các phiên bản Spring gần đây,
    // nhưng thêm vào cho rõ ràng cũng tốt.
    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }


    @GetMapping
    public List<Staff> getAllStaff() {
        return staffService.getAllStaff();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Staff> getStaffById(@PathVariable Integer id) {
        return staffService.getStaffById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Staff> createStaff(@RequestBody Staff staff) {
        Staff savedStaff = staffService.saveStaff(staff);
        return new ResponseEntity<>(savedStaff, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Staff> updateStaff(@PathVariable Integer id, @RequestBody Staff staffDetails) {
        return staffService.getStaffById(id)
                .map(existingStaff -> {
                    existingStaff.setFullName(staffDetails.getFullName());
                    existingStaff.setPhone(staffDetails.getPhone());
                    existingStaff.setEmail(staffDetails.getEmail());
                    existingStaff.setPosition(staffDetails.getPosition());
                    existingStaff.setDepartment(staffDetails.getDepartment());
                    Staff updatedStaff = staffService.saveStaff(existingStaff);
                    return ResponseEntity.ok(updatedStaff);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStaff(@PathVariable Integer id) {
        if (staffService.getStaffById(id).isPresent()) {
            staffService.deleteStaffById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}