package com.praveen.suppliertracker.repository;

import com.praveen.suppliertracker.model.SupplierTicket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SupplierTicketRepository extends JpaRepository<SupplierTicket, Long> {
    List<SupplierTicket> findByStatus(SupplierTicket.Status status);
    List<SupplierTicket> findBySupplierNameContainingIgnoreCase(String supplierName);
    long countByStatus(SupplierTicket.Status status);
}
