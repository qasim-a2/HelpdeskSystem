package helpdesk.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import helpdesk.exception.InvalidStatusException;

// this unit tests for the class of the ticket. checking if the ticket stores its details
// also checks if status can be changed
class TicketTest {

    // brand new ticket's status must always be "open"
    @Test
    void newTicketStartsAsOpen() {
        Ticket ticket = new Ticket(1, "Dan Taylor", "Printer Jammed", "High");
        assertEquals("Open", ticket.getStatus());

    }

    // consuctroctor storing every data/detail given
    @Test
    void constructorStoresTicketDetails() {
        Ticket ticket = new Ticket(7, "Ben Khan", "Cannot log into Outlook", "Medium");
        assertEquals(7, ticket.getId());
        assertEquals("Ben Khan", ticket.getCustomerName());
        assertEquals("Cannot log into Outlook", ticket.getDescription());
        assertEquals("Medium", ticket.getPriority());
    }

    // setStatus should be changing the status to the new value
    @Test
    void setStatusChangesStatus() throws InvalidStatusException {
        Ticket ticket = new Ticket(2, "Alex Lee", "Monitor flickering and not working", "Low");
        ticket.setStatus("In Progress");
        assertEquals("In Progress", ticket.getStatus());
    }
    // new ticket should have no assigned agent

    @Test
    void newTicketStartsUnassigned() {
        Ticket ticket = new Ticket(3, "Sam Ahmed", "Laptop won't power on", "Medium");
        assertEquals("Unassigned", ticket.getAgent());

    }

    // setAgent stores Agent name
    @Test
    void setAgentAssignsAgent() {
        Ticket ticket = new Ticket(4, "Sam Ahmed", "Laptop won't power on", "Medium");
        ticket.setAgent("Michael Jackson");
        assertEquals("Michael Jackson", ticket.getAgent());

    }

    // new ticket shoiuld have no notes
    @Test
    void newTicketHasNoNotes() {
        Ticket ticket = new Ticket(5, "Tasha Green", "VPN failing", "High");
        assertEquals("", ticket.getNotes());
    }

    // adding two notes keeps both in order
    @Test
    void addNoteKeepsPreviousNotes() {
        Ticket ticket = new Ticket(6, "Tasha Green", "VPN failing", "High");
        ticket.addNote("No answer from user");
        ticket.addNote("Reset VPN profile");
        assertEquals("- No answer from user\n- Reset VPN profile\n", ticket.getNotes());

    }

    // Critical ticket has 4 hr target resolution time
    @Test
    void criticalTicketHasFourHourTarget() {
        Ticket ticket = new Ticket(8, "Holly Weaver", "No wifi", "Critical");
        assertEquals(4, ticket.getTargetHours());

    }

    // madeup status is rejected and status sytays the same
    @Test
    void invalidStatusIsRejected() {
        Ticket ticket = new Ticket(1, "Dan Taylor", "Printer jammed", "High");
        assertThrows(InvalidStatusException.class, () -> ticket.setStatus("Apple"));
        assertEquals("Open", ticket.getStatus());
    }

    // once a ticket is closed it cant be reopened
    @Test
    void closedTicketCannotBeReopened() throws InvalidStatusException {
        Ticket ticket = new Ticket(1, "Dan Taylor", "Printer jammed", "High");
        ticket.setStatus("Closed");
        assertThrows(InvalidStatusException.class, () -> ticket.setStatus("Open"));
        assertEquals("Closed", ticket.getStatus());
    }

}
