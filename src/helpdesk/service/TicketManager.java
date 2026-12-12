package helpdesk.service;

import helpdesk.exception.TicketNotFoundException;
import helpdesk.model.HardwareTicket;
import helpdesk.model.NetworkTicket;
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

    // creates a general ticket and stores; returns null if array is full
    public Ticket addTicket(String customerName, String description, String priority) {
        if (isFull()) {
            return null;
        }
        return store(new Ticket(nextId, customerName, description, priority));
    }

    // creates hardware ticket with asset tag and stores
    public Ticket addHardwareTicket(String customerName, String description, String priority, String assetTag) {
        if (isFull()) {
            return null;
        }
        return store(new HardwareTicket(nextId, customerName, description, priority, assetTag));
    }

    //creates network ticket, number of users affected and stores
    public Ticket addNetworkTicket(String customerName, String description, String priority, int usersAffected) {
        if (isFull()) {
            return null;
        }
        return store(new NetworkTicket(nextId, customerName, description, priority, usersAffected));
    }

    // puts any type of ticket in next free slot and moves id counter on
    // private ticket because only this class should chnage array
    private Ticket store(Ticket ticket) {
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
    public Ticket findTicketById(int id) throws TicketNotFoundException {
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i].getId() == id) {
                return tickets[i];
            }
        }
        throw new TicketNotFoundException("No Ticket found with the entered ID " + id + ".");
    }

    // this bit returns a copy containing the only filled slots
    // so callers can't change the managers own array
    public Ticket[] getAllTickets() {
        return Arrays.copyOf(tickets, ticketCount);

    }

    // counts how many tickets have given status
    public int countByStatus(String status) {
        int count = 0;
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i].getStatus().equals(status)) {
                count++;
            }
        }
        return count;
    }

    // counts how many tickets have given priority
    public int countByPriority(String priority) {
        int count = 0;
        for (int i = 0; i < ticketCount; i++) {
            if (tickets[i].getPriority().equals(priority)) {
                count++;
            }
        }
        return count;

    }

}
