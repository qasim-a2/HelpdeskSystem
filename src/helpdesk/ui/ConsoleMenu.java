package helpdesk.ui;

import helpdesk.exception.InvalidStatusException;
import helpdesk.exception.TicketNotFoundException;
import helpdesk.model.Ticket;
import helpdesk.service.TicketManager;
import java.util.Scanner;

public class ConsoleMenu {

    // 1 shared scanner for whole options list created once
    // because input is read every time the option is selected
    private final Scanner input = new Scanner(System.in);

    // one TicketManager for the whole menu so tickets are kept between choice
    private final TicketManager manager = new TicketManager(50);

    // now is the list of options the user can choose after action is complete
    // seperate so text is in one place, loop is short and easy to find/read
    // adding a new option later, can be done so below
    public void displayMenu() {
        System.out.println("=== Corporate Resources ===");
        System.out.println("1. Log a new ticket");
        System.out.println("2. View all tickets / open tickets only");
        System.out.println("3. Assign a ticket to an agent");
        System.out.println("4. Update ticket status");
        System.out.println("5. Add an internal note to a ticket");
        System.out.println("6. Generate a SLA report");
        System.out.println("7. Exit");
    }
    // asks user to pick a menu option and returns the number they selected
    // so rest of meny can decide what to do with it

    public int readChoice() {
        System.out.print("Enter your choice:");
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("That's not a number. Please enter 1 to 7: ");
        }
        int choice = input.nextInt();
        input.nextLine();
        return choice;
    }

    // This bit shows the question and keeps asking until user types a whole no, if 
    // typing letters would crash system
    public int readInt(String question) {
        System.out.print(question);
        while (!input.hasNextInt()) {
            input.next();
            System.out.print("Please enter a number and try again: ");
        }
        int number = input.nextInt();
        input.nextLine();
        return number;
    }

    // this asks for ticket details, stores and shows new ticket iD
    public void logTicket() {
        System.out.print("Customer name: ");
        String customerName = input.nextLine();

        System.out.print("Description of the issue: ");
        String description = input.nextLine();

        System.out.print("Priority (Low, Medium, High, Critical): ");
        String priority = input.nextLine();

        int type = readInt("Type (1 General, 2 Hardware, 3 Network): ");

        Ticket ticket;
        if (type == 2) {
            System.out.print("Asset Tag (e.g. PC-10001): ");
            String assetTag = input.nextLine();
            ticket = manager.addHardwareTicket(customerName, description, priority, assetTag);
        } else if (type == 3) {
            int usersAffected = readInt("Number of Affected Users: ");
            ticket = manager.addNetworkTicket(customerName, description, priority, usersAffected);
        } else {
            ticket = manager.addTicket(customerName, description, priority);
        }

        if (ticket == null) {
            System.out.println("The system is at capacity. Please try again later as no more tickets can be logged.");
        } else {
            System.out.println("Ticket " + ticket.getId() + " logged.");
        }
    }

    // this shows eevery stores ticket on its own line,
    // or message if no tickets logged yet 
    public void viewTickets() {
        Ticket[] tickets = manager.getAllTickets();

        if (tickets.length == 0) {
            System.out.println("No tickets logged yet.");
            return;

        }

        System.out.println("=== All tickets ===");
        for (int i = 0; i < tickets.length; i++) {
            Ticket ticket = tickets[i];
            System.out.println("#" + ticket.getId() + " | " + ticket.getType() + " | " + ticket.getCustomerName() + " | " + ticket.getDescription() + " | " + ticket.getPriority() + " (" + ticket.getTargetHours() + "h target) | " + ticket.getStatus() + " | " + ticket.getAgent());
            System.out.print(ticket.getNotes());
        }
    }
// this asks for the ticket id, and finds it to change the satus, if no ticket has the id then it shows a  exceptionmessage

    public void updateTicketStatus() {
        int id = readInt("Enter the Ticket ID: ");

        try {
            Ticket ticket = manager.findTicketById(id);
            System.out.print("New status (Open, In Progress, Resolved, Closed): ");
            String newStatus = input.nextLine();
            ticket.setStatus(newStatus);
            System.out.println("Ticket " + ticket.getId() + " updated to " + newStatus + ".");
        } catch (TicketNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (InvalidStatusException e) {
            System.out.println(e.getMessage());
        }

    }

    // asks for ticket id finds and assigns an agent
    public void assignAgent() {
        int id = readInt("Please enter the Ticket ID: ");

        try {
            Ticket ticket = manager.findTicketById(id);
            System.out.print("Agent Name: ");
            String agentName = input.nextLine();
            ticket.setAgent(agentName);
            System.out.println("Ticket " + ticket.getId() + " assigned to " + agentName + ".");
        } catch (TicketNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // asks for ticket id finds and adds note
    public void addNoteToTicket() {
        int id = readInt("Please enter the Ticket ID: ");

        try {
            Ticket ticket = manager.findTicketById(id);
            System.out.print("Note: ");
            String note = input.nextLine();
            ticket.addNote(note);
            System.out.println("Note added to Ticket " + ticket.getId() + ".");
        } catch (TicketNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // prints summary: totals by statsu and priority; plus urgent stickets sitll open.
    public void showReport() {
        System.out.println("=== SLA Report ===");
        System.out.println("Total Tickets: " + manager.getTicketCount());

        String[] statuses = {"Open", "In Progress", "Resolved", "Closed"};
        System.out.println("By Status:");
        for (String status : statuses) {
            System.out.println(" " + status + ": " + manager.countByStatus(status));
        }

        String[] priorities = {"Critical", "High", "Medium", "Low"};
        System.out.println("By Priority:");
        for (String priority : priorities) {
            System.out.println(" " + priority + ": " + manager.countByPriority(priority));
        }

        System.out.println("Urgent Tickets Open (Critical/High):");
        Ticket[] tickets = manager.getAllTickets();
        int urgent = 0;
        for (Ticket ticket : tickets) {
            boolean isUrgent = ticket.getPriority().equals("Critical") || ticket.getPriority().equals("High");
            boolean isDone = ticket.getStatus().equals("Resolved") || ticket.getStatus().equals("Closed");
            if (isUrgent && !isDone) {
                System.out.println(" #" + ticket.getId() + " " + ticket.getDescription() + " (" + ticket.getPriority() + ", " + ticket.getTargetHours() + "h target)");
                urgent++;
            }
        }
        if (urgent == 0) {
            System.out.println("  None");
        }
    }

    // runs the menu, shows options, reads user choice
    // carries out matching action until user exits
    public void start() {
        int choice;

        //do-white because menu shown once
        // then repeated until user chooses 7 = exit
        do {
            displayMenu();
            choice = readChoice();

            // next is to direct usert to a selectionl if not on menu, error shows
            switch (choice) {
                case 1:
                    logTicket();
                    break;
                case 2:
                    viewTickets();
                    break;
                case 3:
                    assignAgent();
                    break;
                case 4:
                    updateTicketStatus();
                    break;
                case 5:
                    addNoteToTicket();
                    break;
                case 6:
                    showReport();
                    break;
                case 7:
                    System.out.println("Exiting Corporate Resources. Goodbye.");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 1 to 7.");

            }

        } while (choice != 7);
    }
}
