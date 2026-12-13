package helpdesk.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import helpdesk.exception.InvalidStatusException;
import helpdesk.exception.TicketNotFoundException;
import helpdesk.model.Ticket;

// this checks the ticket manager class and checks the tickets are stored in the array
// gets unique ids, can be found by ID and that full array is handled
class TicketManagerTest {

    // brand new manager has no tickets inside of it
    @Test
    void newManagerHasNoTickets() {
        TicketManager manager = new TicketManager(5);
        assertEquals(0, manager.getTicketCount());

    }

    // add ticket should make the ticket count go up to 1
    @Test
    void addTicketIncreasesCount() {
        TicketManager manager = new TicketManager(5);
        manager.addTicket("Dan Taylor", "Printer jammed", "High");
        assertEquals(1, manager.getTicketCount());
    }

    // each new ticket gets next id so e.g. 4,5,6
    @Test
    void ticketsGetIdsInOrder() {
        TicketManager manager = new TicketManager(5);
        Ticket first = manager.addTicket("Dan Taylor", "Printer jammed", "High");
        Ticket second = manager.addTicket("Ben Khan", "Cannot log into Outlook", "Medium");
        assertEquals(1, first.getId());
        assertEquals(2, second.getId());

    }

    // searching id returns the ticket (only if it exsts)
    @Test
    void findTicketIdFindsExistingTicket() throws TicketNotFoundException {
        TicketManager manager = new TicketManager(5);
        manager.addTicket("Dan Taylor", "Printer jammed", "High");
        manager.addTicket("Ben Khan", "Cannot log into Outlook", "Medium");
        Ticket found = manager.findTicketById(2);
        assertEquals("Ben Khan", found.getCustomerName());
    }

    // this test searches id and if it deosnt exist then ticketnotfoundexceptio
    @Test
    void findTicketByIdThrowsWhenMissing() {
        TicketManager manager = new TicketManager(5);
        manager.addTicket("Dan Taylor", "Printer jammed", "High");
        assertThrows(TicketNotFoundException.class, () -> manager.findTicketById(99));
    }

    // Capacity is one ticket at a time, second add should fail and returns null
    @Test
    void addTicketReturnsNullWhenFull() {
        TicketManager manager = new TicketManager(1);
        manager.addTicket("Dan Taylor", "Printer jammed", "High");
        assertNull(manager.addTicket("Ben Khan", "Cannot log into Outlook", "Medium"));

    }

    // a hardware ticket should be stored with right type and enxt ID
    @Test
    void addHardwareTicketStoresHardwareType() {
        TicketManager manager = new TicketManager(5);
        manager.addTicket("Dan Taylor", "Printer jammed", "High");
        Ticket ticket = manager.addHardwareTicket("Ava Brookes", "Screen cracked", "Medium", "PC-10234");
        assertEquals("Hardware", ticket.getType());
        assertEquals(2, ticket.getId());
    }

    // network ticket with 6 affeced users stores as Critical priority
    @Test
    void addNetworkTicketStoresNetworkType() throws TicketNotFoundException {
        TicketManager manager = new TicketManager(5);
        Ticket ticket = manager.addNetworkTicket("Harry Adams", "Office wifi down", "Low", 6);
        assertEquals("Network", manager.findTicketById(1).getType());
        assertEquals("Critical", ticket.getPriority());
    }

    // counts only ticket with matching statuses
    @Test
    void countByStatusCountsMatchingTickets() throws TicketNotFoundException, InvalidStatusException {
        TicketManager manager = new TicketManager(5);
        manager.addTicket("Dan Taylor", "Printer jammed", "High");
        manager.addTicket("Ben Khan", "Cannot log into Outlook", "Medium");
        manager.findTicketById(1).setStatus("Resolved");
        assertEquals(1, manager.countByStatus("Open"));
        assertEquals(1, manager.countByStatus("Resolved"));
        assertEquals(0, manager.countByStatus("Closed"));

    }

    // network ticket with 6 users counts as Critical, even if priority was logged as low
    @Test
    void countByPriorityCountsNetworkTicketAsCritical() {
        TicketManager manager = new TicketManager(5);
        manager.addTicket("Dan Taylor", "Printer jammed", "Critical");
        manager.addNetworkTicket("Harry Adams", "Office wifi down", "Low", 6);
        manager.addTicket("Ben Khan", "Cannot log into Outlook", "Medium");
        assertEquals(2, manager.countByPriority("Critical"));
        assertEquals(1, manager.countByPriority("Medium"));

    }

}
