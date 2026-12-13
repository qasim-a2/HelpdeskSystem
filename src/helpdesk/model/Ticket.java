package helpdesk.model;

import helpdesk.exception.InvalidStatusException;

// represents 1 helpdesk ticket, reported by user
public class Ticket {

    // fields are private so other classes can't change
    // any changes go through methods below
    private int id;
    private String customerName;
    private String description;
    private String priority;
    private String status;
    private String agent;
    private String notes;

    // New ticket creation. New ticket starts with status "Open"
    public Ticket(int id, String customerName, String description, String priority) {
        this.id = id;
        this.customerName = customerName;
        this.description = description;
        this.priority = priority;
        this.status = "Open";
        this.agent = "Unassigned";
        this.notes = "";

    }

    // Read only bits, no change rule (known as getters)
    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    public String getAgent() {
        return agent;
    }

    public String getNotes() {
        return notes;
    }

    // this bit links to get notes, adds a new note line and keeps prev. note
    public void addNote(String note) {
        notes = notes + "- " + note + "\n";

    }

    // status can be set to whatever option as its being worked on e.g. open, in prog, resolved, closed.)
    // id, customername, ticket description remain fixed once a new ticket is created
    public void setStatus(String newStatus) throws InvalidStatusException {
        if (status.equals("Closed")) {
            throw new InvalidStatusException("Ticket " + id + " is closed and cannot be changed.");
        }
        if (!newStatus.equals("Open") && !newStatus.equals("In Progress") && !newStatus.equals("Resolved") && !newStatus.equals("Closed")) {
            throw new InvalidStatusException("\"" + newStatus + "\" is not a valid status.");
        }
        status = newStatus;
    }
    
    // a agent/tech can be assigned or changed whilst ticket is being worked on
    public void setAgent(String agent) {
        this.agent = agent;
    }
    // type of ticket / subclasses

    public String getType() {
        return "General";
    }

    // target resolution hours, based on prio, SLA times 
    public int getTargetHours() {
        switch (getPriority()) {
            case "Critical":
                return 4;
            case "High":
                return 8;
            case "Medium":
                return 24;
            default:
                return 72;
        }
    }
}
