package helpdesk.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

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
    void setStatusChangesStatus() {
        Ticket ticket = new Ticket(2, "Alex Lee", "Monitor flickering and not working", "Low");
        ticket.setStatus("In Progress");
        assertEquals("In Progress", ticket.getStatus());
    }

}
