package com.praveen.suppliertracker.config;

import com.praveen.suppliertracker.model.AppUser;
import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.repository.AppUserRepository;
import com.praveen.suppliertracker.service.TicketService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Seeds demo users/tickets for local runs only. Demo passwords are documented in README. */
@Configuration
public class DataSeeder {
    @Bean
    CommandLineRunner seed(AppUserRepository users, TicketService tickets, PasswordEncoder encoder) {
        return args -> {
            if (users.findByUsername("admin").isEmpty()) {
                users.save(new AppUser("admin", encoder.encode("admin123"), "ROLE_ADMIN"));
            }
            if (users.findByUsername("praveen").isEmpty()) {
                users.save(new AppUser("praveen", encoder.encode("user123"), "ROLE_USER"));
            }
            if (tickets.listAll().isEmpty()) {
                tickets.create(new SupplierTicket("ASN file rejected by buyer portal",
                    "Acme Components", SupplierTicket.Priority.HIGH, "praveen"));
                tickets.create(new SupplierTicket("Certificate of conformance upload failing",
                    "Northwind Aerospace Parts", SupplierTicket.Priority.MEDIUM, "praveen"));
            }
        };
    }
}
