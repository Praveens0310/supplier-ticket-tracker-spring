package com.praveen.suppliertracker.web;

import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.service.TicketService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tickets")
public class TicketApiController {
    private final TicketService service;
    public TicketApiController(TicketService service) { this.service = service; }

    public record TicketRequest(@NotBlank String title, @NotBlank String supplierName,
                                SupplierTicket.Priority priority, String assignee) {}

    @GetMapping
    public List<SupplierTicket> list() { return service.listAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SupplierTicket create(@Valid @RequestBody TicketRequest request) {
        SupplierTicket.Priority priority =
            request.priority() == null ? SupplierTicket.Priority.MEDIUM : request.priority();
        return service.create(new SupplierTicket(
            request.title(), request.supplierName(), priority, request.assignee()));
    }

    @PatchMapping("/{id}/status")
    public SupplierTicket updateStatus(@PathVariable Long id,
                                       @RequestBody Map<String, String> body) {
        return service.updateStatus(id, SupplierTicket.Status.valueOf(body.get("status")));
    }
}
