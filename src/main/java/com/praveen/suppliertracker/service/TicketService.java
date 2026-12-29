package com.praveen.suppliertracker.service;

import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.repository.SupplierTicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class TicketService {
    private final SupplierTicketRepository repository;
    public TicketService(SupplierTicketRepository repository) { this.repository = repository; }

    /** SLA window in hours by priority: CRITICAL 4h, HIGH 8h, MEDIUM 24h, LOW 72h. */
    public static long slaHours(SupplierTicket.Priority priority) {
        return switch (priority) {
            case CRITICAL -> 4L;
            case HIGH -> 8L;
            case MEDIUM -> 24L;
            case LOW -> 72L;
        };
    }

    @Transactional
    public SupplierTicket create(SupplierTicket ticket) {
        ticket.setSlaDueAt(LocalDateTime.now().plusHours(slaHours(ticket.getPriority())));
        return repository.save(ticket);
    }

    @Transactional
    public SupplierTicket updateStatus(Long id, SupplierTicket.Status status) {
        SupplierTicket ticket = repository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Ticket not found: " + id));
        ticket.setStatus(status);
        return repository.save(ticket);
    }

    public List<SupplierTicket> listAll() { return repository.findAll(); }
    public long countByStatus(SupplierTicket.Status status) { return repository.countByStatus(status); }
}
