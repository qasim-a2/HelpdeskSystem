package helpdesk.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// tests for hardware tickets, extra data and overriden mehthods
class HardwareTicketTest {

    // asset tag given should be stored
    @Test
    void storesAssetTag() {
        HardwareTicket ticket = new HardwareTicket(1, "Tariq Jones", "Screen cracked", "Medium", "PC-10234");
        assertEquals("PC-10234", ticket.getAssetTag());
    }

    // overriden getType should say hardware
    @Test
    void typeIsHardware() {
        HardwareTicket ticket = new HardwareTicket(1, "Tariq Jones", "Screen cracked", "Medium", "PC-10234");
        assertEquals("Hardware", ticket.getType());
    }

    // Resolution time for high is 8 hrs + 8 for site visit
    @Test
    void targetHoursIncludeSiteVisit() {
        HardwareTicket ticket = new HardwareTicket(1, "Tariq Jones", "Screen cracked", "High", "PC-10234");
        assertEquals(16, ticket.getTargetHours());
    }

    // polymorphism: stored as ticket, but behaves like hardware
    @Test
    void hardwareTicketIsAlsoATicket() {
        Ticket ticket = new HardwareTicket(1, "Tariq Jones", "Screen cracked", "Low", "PC-10234");
        assertEquals("Hardware", ticket.getType());
        assertEquals(80, ticket.getTargetHours());
    }
}
