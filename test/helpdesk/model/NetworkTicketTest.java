package helpdesk.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

// tests for Network Ticket: users affected and auto crticial rule
class NetworkTicketTest {

    // 5 or more users makes ticket critical, whatever was enttered
    @Test
    void fiveUsersMakeTicketCritical() {
        NetworkTicket ticket = new NetworkTicket(1, "Tommy Egan", "Wifi down", "Low", 5);
        assertEquals("Critical", ticket.getPriority());
    }

    // fever than 5 users keeps same entered priority
    @Test
    void fewUsersKeepsPriority() {
        NetworkTicket ticket = new NetworkTicket(2, "Tommy Egan", "Printer offline", "Low", 2);
        assertEquals("Low", ticket.getPriority());
    }

    // 4 users is just below the rule, so it stays as entered (boundary)
    @Test
    void fourUsersIsNotCritical() {
        NetworkTicket ticket = new NetworkTicket(3, "Tommy Egan", "Fileshare broken", "Medium", 4);
        assertEquals("Medium", ticket.getPriority());
    }

    // polymorphism: getTargethours uses overriden getPriority. 5 users = 4 jpirs
    @Test
    void criticalTicketHasFourHourTarget() {
        NetworkTicket ticket = new NetworkTicket(4, "Tommy Egan", "Wifi down", "Low", 5);
        assertEquals(4, ticket.getTargetHours());

    }

}

;
