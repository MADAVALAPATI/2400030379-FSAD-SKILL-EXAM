package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.entity.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/supplierorders")
public class SupplierOrderController {

    @Autowired
    private SupplierOrderService supplierOrderService;

    /**
     * POST - Add a new SupplierOrder
     */
    @PostMapping
    public ResponseEntity<?> addSupplierOrder(@RequestBody SupplierOrder supplierOrder) {
        try {
            SupplierOrder savedOrder = supplierOrderService.addSupplierOrder(supplierOrder);
            return new ResponseEntity<>(savedOrder, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(
                    new ErrorResponse("Error", e.getMessage()),
                    HttpStatus.BAD_REQUEST
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ErrorResponse("Error", "Failed to add SupplierOrder: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * GET - Get all SupplierOrders
     */
    @GetMapping
    public ResponseEntity<List<SupplierOrder>> getAllSupplierOrders() {
        List<SupplierOrder> orders = supplierOrderService.getAllSupplierOrders();
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    /**
     * GET - Get SupplierOrder by ID
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getSupplierOrderById(@PathVariable String id) {
        Optional<SupplierOrder> order = supplierOrderService.getSupplierOrderById(id);
        
        if (order.isPresent()) {
            return new ResponseEntity<>(order.get(), HttpStatus.OK);
        } else {
            return new ResponseEntity<>(
                    new ErrorResponse("Not Found", "SupplierOrder with ID " + id + " not found"),
                    HttpStatus.NOT_FOUND
            );
        }
    }

    /**
     * GET - Get SupplierOrders by Status
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<SupplierOrder>> getSupplierOrdersByStatus(@PathVariable String status) {
        List<SupplierOrder> orders = supplierOrderService.getSupplierOrdersByStatus(status);
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    /**
     * GET - Get SupplierOrders by Supplier Name
     */
    @GetMapping("/supplier/{name}")
    public ResponseEntity<List<SupplierOrder>> getSupplierOrdersByName(@PathVariable String name) {
        List<SupplierOrder> orders = supplierOrderService.getSupplierOrdersByName(name);
        return new ResponseEntity<>(orders, HttpStatus.OK);
    }

    /**
     * PUT - Update SupplierOrder
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateSupplierOrder(@PathVariable String id, @RequestBody SupplierOrder supplierOrder) {
        try {
            SupplierOrder updatedOrder = supplierOrderService.updateSupplierOrder(id, supplierOrder);
            return new ResponseEntity<>(updatedOrder, HttpStatus.OK);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(
                    new ErrorResponse("Error", e.getMessage()),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ErrorResponse("Error", "Failed to update SupplierOrder: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * DELETE - Delete SupplierOrder by ID
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteSupplierOrder(@PathVariable String id) {
        try {
            supplierOrderService.deleteSupplierOrder(id);
            return new ResponseEntity<>(
                    new SuccessResponse("Success", "SupplierOrder deleted successfully"),
                    HttpStatus.OK
            );
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(
                    new ErrorResponse("Error", e.getMessage()),
                    HttpStatus.NOT_FOUND
            );
        } catch (Exception e) {
            return new ResponseEntity<>(
                    new ErrorResponse("Error", "Failed to delete SupplierOrder: " + e.getMessage()),
                    HttpStatus.INTERNAL_SERVER_ERROR
            );
        }
    }

    /**
     * Error Response Class
     */
    public static class ErrorResponse {
        public String status;
        public String message;

        public ErrorResponse(String status, String message) {
            this.status = status;
            this.message = message;
        }

        public String getStatus() {
            return status;
        }

        public String getMessage() {
            return message;
        }
    }

    /**
     * Success Response Class
     */
    public static class SuccessResponse {
        public String status;
        public String message;

        public SuccessResponse(String status, String message) {
            this.status = status;
            this.message = message;
        }

        public String getStatus() {
            return status;
        }

        public String getMessage() {
            return message;
        }
    }

}
