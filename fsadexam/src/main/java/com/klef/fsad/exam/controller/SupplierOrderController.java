package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/supplierorder")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    // ==========================================
    // POST - Add SupplierOrder
    // URL: POST http://localhost:8080/supplierorder/add
    // ==========================================
    @PostMapping("/add")
    public ResponseEntity<String> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            String response = supplierOrderService.addSupplierOrder(supplierOrder);
            return new ResponseEntity<>(response, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>("Failed to add Supplier Order: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ==========================================
    // GET - View All SupplierOrders
    // URL: GET http://localhost:8080/supplierorder/viewall
    // ==========================================
    @GetMapping("/viewall")
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        try {
            List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
            return new ResponseEntity<>(orders, HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    // ==========================================
    // GET - View SupplierOrder by ID
    // URL: GET http://localhost:8080/supplierorder/view/{id}
    // ==========================================
    @GetMapping("/view/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable Long id) {
        try {
            SupplierOrder order = supplierOrderService.getSupplierOrderById(id);
            if (order != null) {
                return new ResponseEntity<>(order, HttpStatus.OK);
            } else {
                return new ResponseEntity<>("Supplier Order not found with ID: " + id,
                        HttpStatus.NOT_FOUND);
            }
        } catch (Exception e) {
            return new ResponseEntity<>("Error retrieving Supplier Order: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
