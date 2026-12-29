package com.praveen.suppliertracker.web;

import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.service.TicketService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class TicketController {
    private final TicketService service;
    public TicketController(TicketService service) { this.service = service; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping({"/", "/tickets"})
    public String tickets(Model model) {
        model.addAttribute("tickets", service.listAll());
        model.addAttribute("newTicket", new SupplierTicket("", "", SupplierTicket.Priority.MEDIUM, ""));
        model.addAttribute("priorities", SupplierTicket.Priority.values());
        return "tickets";
    }

    @PostMapping("/tickets")
    public String create(@Valid @ModelAttribute("newTicket") SupplierTicket ticket,
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("tickets", service.listAll());
            model.addAttribute("priorities", SupplierTicket.Priority.values());
            return "tickets";
        }
        service.create(ticket);
        return "redirect:/tickets";
    }
}
