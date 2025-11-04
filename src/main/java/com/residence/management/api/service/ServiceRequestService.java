package com.residence.management.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.residence.management.api.entity.ServiceRequest;
import com.residence.management.api.repository.ServiceRequestRepository;

@Service
public class ServiceRequestService {

    @Autowired
    private ServiceRequestRepository serviceRequestRepository;

    public List<ServiceRequest> getAllServiceRequests() {
        return serviceRequestRepository.findAll();
    }

    public Optional<ServiceRequest> getServiceRequestById(Integer id) {
        return serviceRequestRepository.findById(id);
    }

    public ServiceRequest createServiceRequest(ServiceRequest serviceRequest) {
        serviceRequest.setStatus("Pending");
        return serviceRequestRepository.save(serviceRequest);
    }

    // --- PHƯƠNG THỨC NÀY ĐƯỢC THÊM VÀO ---
    public ServiceRequest updateServiceRequest(ServiceRequest serviceRequest) {
        // Chỉ cần gọi lại phương thức save của repository
        // JPA sẽ tự hiểu đây là cập nhật nếu serviceRequest đã có ID
        return serviceRequestRepository.save(serviceRequest);
    }
    
    // Giữ lại phương thức này nếu bạn muốn có một API riêng chỉ để cập nhật trạng thái
    public ServiceRequest updateServiceRequestStatus(Integer id, String status) {
        ServiceRequest request = serviceRequestRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Không tìm thấy yêu cầu."));
        request.setStatus(status);
        return serviceRequestRepository.save(request);
    }

    public void deleteServiceRequestById(Integer id) {
        serviceRequestRepository.deleteById(id);
    }
}