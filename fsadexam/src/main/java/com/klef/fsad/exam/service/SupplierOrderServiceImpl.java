package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    // ==========================================
    // Add SupplierOrder (POST)
    // ==========================================
    @Override
    public String addSupplierOrder(SupplierOrder supplierOrder) {
        // Validate that ID is not null
        if (supplierOrder.getSupplierOrderId() == null) {
            return "Supplier Order ID must not be null!";
        }

        // Check if ID already exists
        if (supplierOrderRepository.existsById(supplierOrder.getSupplierOrderId())) {
            return "Supplier Order with ID " + supplierOrder.getSupplierOrderId() + " already exists!";
        }

        supplierOrderRepository.save(supplierOrder);
        return "Supplier Order Added Successfully with ID: " + supplierOrder.getSupplierOrderId();
    }

    // ==========================================
    // Get All SupplierOrders (GET)
    // ==========================================
    @Override
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }

    // ==========================================
    // Get SupplierOrder by ID (GET)
    // ==========================================
    @Override
    public SupplierOrder getSupplierOrderById(Long id) {
        Optional<SupplierOrder> optional = supplierOrderRepository.findById(id);
        return optional.orElse(null);
    }
}
