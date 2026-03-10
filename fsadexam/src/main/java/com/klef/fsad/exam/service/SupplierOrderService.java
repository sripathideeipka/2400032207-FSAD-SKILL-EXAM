package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.SupplierOrder;

import java.util.List;

public interface SupplierOrderService {

    // Add a new SupplierOrder
    String addSupplierOrder(SupplierOrder supplierOrder);

    // Get all SupplierOrders
    List<SupplierOrder> getAllSupplierOrders();

    // Get SupplierOrder by ID
    SupplierOrder getSupplierOrderById(Long id);
}
