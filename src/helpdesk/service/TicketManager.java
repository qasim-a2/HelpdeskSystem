package helpdesk.service;

import helpdesk.model.Ticket;
import java.util.Arrays;

// this bit stores and manages all helpdesk tickets
// it keeps the rules for adding and finidn gtickets out of the menu 
// so that the bit can be tested without typing anything in
public class TicketManager {

    // fixed array holding the tickets.
    // only first ticketCount slots are used; rest stay null
    private final Ticket[] tickets;
    private int ticketCount = 0;

    // ID the new ticket gets. Starts off from 1 and goes up by one
    // allows for unique id 
    private int nextId = 1;

    // creates manager that holds capactiy tickets
    // passing the size in makes it to test when the capacity is full
    public TicketManager(int capacity) {
        tickets = new Ticket[capacity];

    }

    // this bit creates a new ticket, stores in free slot and returns
    // returns "null" if array is full/at capacity
    public Ticket addTicket(String customerName, String description, String priority) {
        if (isFull()) {
            return null;
        }
        Ticket ticket = new Ticket(nextId, customerName, description, priority);
        tickets[ticketCount] = ticket;
        ticketCount++;
        nextId++;
        return ticket;
    }

    // this is true when every slot in array is used up
    public boolean isFull() {
        return ticketCount == tickets.length;

    }
    // the ticket count of stored tickets

    public int getTicketCount() {
        return ticketCount;
    }

    // this bit looks through the tickets in the stored with a matching iD
    // if no ticket is found with the entered id, returned null
    public Ticket findTicketById(int id) {
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i].getId() == id) {
                return tickets[i];
            }
        }
        return null;
    }

    // this bit returns a copy containing the only filled slots
    // so callers can't change the managers own array
    public Ticket[] getAllTickets() {
        return Arrays.copyOf(tickets, ticketCount);

    }

}
