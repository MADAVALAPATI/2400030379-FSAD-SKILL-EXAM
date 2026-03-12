package com.klef.fsad.exam.repository;

import com.klef.fsad.exam.entity.SupplierOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SupplierOrderRepository extends JpaRepository<SupplierOrder, String> {

    /**
     * Find all SupplierOrders by status
     */
    List<SupplierOrder> findByStatus(String status);

    /**
     * Find all SupplierOrders by supplier name
     */
    List<SupplierOrder> findByName(String name);

    /**
     * Check if SupplierOrder exists by ID
     */
    boolean existsBySupplierOrderId(String supplierOrderId);

}
