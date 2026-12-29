package com.praveen.suppliertracker;

import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.service.TicketService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TicketServiceTest {
    @Test
    void slaHoursByPriority() {
        assertEquals(4L, TicketService.slaHours(SupplierTicket.Priority.CRITICAL));
        assertEquals(8L, TicketService.slaHours(SupplierTicket.Priority.HIGH));
        assertEquals(24L, TicketService.slaHours(SupplierTicket.Priority.MEDIUM));
        assertEquals(72L, TicketService.slaHours(SupplierTicket.Priority.LOW));
    }
}
