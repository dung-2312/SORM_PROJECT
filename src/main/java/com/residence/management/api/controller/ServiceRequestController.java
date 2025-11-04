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

import com.residence.management.api.entity.ServiceRequest;
import com.residence.management.api.service.ServiceRequestService;

@RestController
@RequestMapping("/api/servicerequests")
public class ServiceRequestController {

    // 1. Xóa @Autowired và thêm 'final'
    private final ServiceRequestService serviceRequestService;

    // 2. Tạo hàm khởi tạo (constructor) để tiêm phụ thuộc
    public ServiceRequestController(ServiceRequestService serviceRequestService) {
        this.serviceRequestService = serviceRequestService;
    }


    @GetMapping
    public List<ServiceRequest> getAllServiceRequests() {
        return serviceRequestService.getAllServiceRequests();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceRequest> getServiceRequestById(@PathVariable Integer id) {
        return serviceRequestService.getServiceRequestById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ServiceRequest> createServiceRequest(@RequestBody ServiceRequest serviceRequest) {
        ServiceRequest savedRequest = serviceRequestService.createServiceRequest(serviceRequest);
        return new ResponseEntity<>(savedRequest, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceRequest> updateServiceRequest(@PathVariable Integer id, @RequestBody ServiceRequest requestDetails) {
        return serviceRequestService.getServiceRequestById(id)
                .map(existingRequest -> {
                    existingRequest.setStatus(requestDetails.getStatus());
                    existingRequest.setDescription(requestDetails.getDescription());
                    ServiceRequest updatedRequest = serviceRequestService.updateServiceRequest(existingRequest);
                    return ResponseEntity.ok(updatedRequest);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteServiceRequest(@PathVariable Integer id) {
        if (serviceRequestService.getServiceRequestById(id).isPresent()) {
            serviceRequestService.deleteServiceRequestById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}