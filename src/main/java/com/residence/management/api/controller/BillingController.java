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

import com.residence.management.api.entity.Billing;
import com.residence.management.api.service.BillingService;

@RestController
@RequestMapping("/api/bills")
public class BillingController {

    // 1. Xóa @Autowired và thêm 'final'
    private final BillingService billingService;

    // 2. Tạo hàm khởi tạo (constructor) để tiêm phụ thuộc
    public BillingController(BillingService billingService) {
        this.billingService = billingService;
    }

    @GetMapping
    public List<Billing> getAllBills() {
        return billingService.getAllBills();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Billing> getBillById(@PathVariable Integer id) {
        return billingService.getBillById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Billing> createBill(@RequestBody Billing bill) {
        Billing savedBill = billingService.createBill(bill);
        return new ResponseEntity<>(savedBill, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Billing> updateBill(@PathVariable Integer id, @RequestBody Billing billDetails) {
        return billingService.getBillById(id)
                .map(existingBill -> {
                    existingBill.setStatus(billDetails.getStatus());
                    existingBill.setAmount(billDetails.getAmount());
                    existingBill.setDueDate(billDetails.getDueDate());
                    existingBill.setPaymentMethod(billDetails.getPaymentMethod());
                    Billing updatedBill = billingService.updateBill(existingBill);
                    return ResponseEntity.ok(updatedBill);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBill(@PathVariable Integer id) {
        if (billingService.getBillById(id).isPresent()) {
            billingService.deleteBillById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}