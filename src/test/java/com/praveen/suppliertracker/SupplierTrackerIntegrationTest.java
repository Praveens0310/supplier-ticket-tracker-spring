package com.praveen.suppliertracker;

import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.repository.SupplierTicketRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestBuilders.formLogin;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class SupplierTrackerIntegrationTest {
    @Autowired MockMvc mockMvc;
    @Autowired SupplierTicketRepository repository;

    @Test
    void unauthenticatedRedirectsToLogin() throws Exception {
        mockMvc.perform(get("/tickets")).andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrlPattern("**/login"));
    }

    @Test
    void seededUserCanFormLogin() throws Exception {
        mockMvc.perform(formLogin("/login").user("praveen").password("user123"))
            .andExpect(status().is3xxRedirection())
            .andExpect(redirectedUrl("/tickets"));
    }

    @Test
    void wrongPasswordIsRejected() throws Exception {
        mockMvc.perform(formLogin("/login").user("praveen").password("wrong"))
            .andExpect(redirectedUrl("/login?error"));
    }

    @Test
    void apiCreateAndListWithBasicAuth() throws Exception {
        mockMvc.perform(post("/api/tickets").with(httpBasic("admin", "admin123"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"PO acknowledgement missing\",\"supplierName\":\"Acme Components\",\"priority\":\"CRITICAL\",\"assignee\":\"praveen\"}"))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.title").value("PO acknowledgement missing"))
            .andExpect(jsonPath("$.status").value("OPEN"))
            .andExpect(jsonPath("$.slaDueAt").exists());
        mockMvc.perform(get("/api/tickets").with(httpBasic("praveen", "user123")))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray());
    }

    @Test
    void apiRejectsBlankTitle() throws Exception {
        mockMvc.perform(post("/api/tickets").with(httpBasic("admin", "admin123"))
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"title\":\"\",\"supplierName\":\"Acme\"}"))
            .andExpect(status().isBadRequest());
    }

    @Test
    void jpaRepositoryPersistsAndQueries() {
        SupplierTicket saved = repository.save(new SupplierTicket(
            "Quality escape report pending", "Northwind Aerospace Parts",
            SupplierTicket.Priority.HIGH, "praveen"));
        assertNotNull(saved.getId());
        assertFalse(repository.findBySupplierNameContainingIgnoreCase("northwind").isEmpty());
        assertTrue(repository.countByStatus(SupplierTicket.Status.OPEN) >= 1);
    }
}
