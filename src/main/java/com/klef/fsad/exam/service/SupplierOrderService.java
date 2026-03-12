package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class SupplierOrderService {

    @Autowired
    private SupplierOrderRepository supplierOrderRepository;

    /**
     * Add a new SupplierOrder (POST operation)
     */
    public SupplierOrder addSupplierOrder(SupplierOrder supplierOrder) {
        if (supplierOrder.getSupplierOrderId() == null || supplierOrder.getSupplierOrderId().isEmpty()) {
            throw new IllegalArgumentException("SupplierOrder ID cannot be null or empty");
        }
        
        if (supplierOrderRepository.existsById(supplierOrder.getSupplierOrderId())) {
            throw new IllegalArgumentException("SupplierOrder with ID " + supplierOrder.getSupplierOrderId() + " already exists");
        }
        
        return supplierOrderRepository.save(supplierOrder);
    }

    /**
     * Get all SupplierOrders (GET operation)
     */
    public List<SupplierOrder> getAllSupplierOrders() {
        return supplierOrderRepository.findAll();
    }

    /**
     * Get SupplierOrder by ID (GET operation)
     */
    public Optional<SupplierOrder> getSupplierOrderById(String id) {
        return supplierOrderRepository.findById(id);
    }

    /**
     * Get all SupplierOrders by status (GET operation)
     */
    public List<SupplierOrder> getSupplierOrdersByStatus(String status) {
        return supplierOrderRepository.findByStatus(status);
    }

    /**
     * Get all SupplierOrders by supplier name (GET operation)
     */
    public List<SupplierOrder> getSupplierOrdersByName(String name) {
        return supplierOrderRepository.findByName(name);
    }

    /**
     * Update SupplierOrder
     */
    public SupplierOrder updateSupplierOrder(String id, SupplierOrder supplierOrder) {
        Optional<SupplierOrder> existingOrder = supplierOrderRepository.findById(id);
        
        if (existingOrder.isPresent()) {
            SupplierOrder order = existingOrder.get();
            if (supplierOrder.getName() != null) {
                order.setName(supplierOrder.getName());
            }
            if (supplierOrder.getDate() != null) {
                order.setDate(supplierOrder.getDate());
            }
            if (supplierOrder.getStatus() != null) {
                order.setStatus(supplierOrder.getStatus());
            }
            if (supplierOrder.getQuantity() != null) {
                order.setQuantity(supplierOrder.getQuantity());
            }
            if (supplierOrder.getUnitPrice() != null) {
                order.setUnitPrice(supplierOrder.getUnitPrice());
            }
            if (supplierOrder.getTotalAmount() != null) {
                order.setTotalAmount(supplierOrder.getTotalAmount());
            }
            if (supplierOrder.getDescription() != null) {
                order.setDescription(supplierOrder.getDescription());
            }
            if (supplierOrder.getDeliveryDate() != null) {
                order.setDeliveryDate(supplierOrder.getDeliveryDate());
            }
            return supplierOrderRepository.save(order);
        }
        throw new IllegalArgumentException("SupplierOrder with ID " + id + " not found");
    }

    /**
     * Delete SupplierOrder by ID
     */
    public void deleteSupplierOrder(String id) {
        if (!supplierOrderRepository.existsById(id)) {
            throw new IllegalArgumentException("SupplierOrder with ID " + id + " not found");
        }
        supplierOrderRepository.deleteById(id);
    }

}
