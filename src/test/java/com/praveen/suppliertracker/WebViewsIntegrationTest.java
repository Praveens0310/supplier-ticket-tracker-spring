package com.praveen.suppliertracker;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.httpBasic;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class WebViewsIntegrationTest {
    @Autowired MockMvc mockMvc;

    @Test
    void loginJspViewResolves() throws Exception {
        mockMvc.perform(get("/login"))
            .andExpect(status().isOk())
            .andExpect(view().name("login"))
            .andExpect(forwardedUrl("/WEB-INF/jsp/login.jsp"));
    }

    @Test
    void ticketsJspViewResolvesForAuthenticatedUser() throws Exception {
        mockMvc.perform(get("/tickets").with(httpBasic("praveen", "user123")))
            .andExpect(status().isOk())
            .andExpect(view().name("tickets"))
            .andExpect(model().attributeExists("tickets"))
            .andExpect(forwardedUrl("/WEB-INF/jsp/tickets.jsp"));
    }

    @Test
    void jsfDashboardRendersCounts() throws Exception {
        mockMvc.perform(get("/dashboard.xhtml").with(httpBasic("praveen", "user123")))
            .andExpect(status().isOk())
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Supplier Tickets Dashboard")))
            .andExpect(content().string(org.hamcrest.Matchers.containsString("Total tickets")));
    }
}
