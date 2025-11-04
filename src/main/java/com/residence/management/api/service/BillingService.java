package com.residence.management.api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.residence.management.api.entity.Billing;
import com.residence.management.api.repository.BillingRepository;

@Service
public class BillingService {

    @Autowired
    private BillingRepository billingRepository;

    public List<Billing> getAllBills() {
        return billingRepository.findAll();
    }

    public Optional<Billing> getBillById(Integer id) {
        return billingRepository.findById(id);
    }

    public Billing createBill(Billing bill) {
        // Logic khi tạo mới: mặc định là chưa thanh toán
        bill.setStatus("Unpaid");
        return billingRepository.save(bill);
    }

    // --- PHƯƠNG THỨC NÀY ĐƯỢC THÊM VÀO ĐỂ XỬ LÝ CẬP NHẬT ---
    public Billing updateBill(Billing bill) {
        // Chỉ đơn giản là gọi lại phương thức save của repository
        // JPA sẽ tự hiểu đây là cập nhật nếu bill đã có ID
        return billingRepository.save(bill);
    }

    public void deleteBillById(Integer id) {
        billingRepository.deleteById(id);
    }
}