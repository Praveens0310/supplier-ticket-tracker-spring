package com.praveen.suppliertracker.web;

import com.praveen.suppliertracker.model.SupplierTicket;
import com.praveen.suppliertracker.service.TicketService;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

/** JSF backing bean for dashboard.xhtml. JoinFaces exposes Spring beans to
 *  Jakarta Faces EL, so #{dashboardBean...} resolves to this component. */
@Component("dashboardBean")
@RequestScope
public class DashboardBean {
    private final TicketService service;
    public DashboardBean(TicketService service) { this.service = service; }

    public long getOpenCount() { return service.countByStatus(SupplierTicket.Status.OPEN); }
    public long getInProgressCount() { return service.countByStatus(SupplierTicket.Status.IN_PROGRESS); }
    public long getResolvedCount() { return service.countByStatus(SupplierTicket.Status.RESOLVED); }
    public long getTotalCount() { return service.listAll().size(); }
}
