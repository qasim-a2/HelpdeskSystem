package helpdesk.ui;

import java.util.Scanner;

public class ConsoleMenu {

    // 1 shared scanner for whole options list created once
    // because input is read every time the option is selected
    private final Scanner input = new Scanner(System.in);

    // now is the list of options the user can choose after action is complete
    // seperate so text is in one place, loop is short and easy to find/read
    // adding a new option later, can be done so below
    public void displayMenu() {
        System.out.println("=== Corporate Resources ===");
        System.out.println("1. Log a new ticket");
        System.out.println("2. View all tickets / open tickets only");
        System.out.println("3. Assign a ticket to a technician");
        System.out.println("4. Update ticket status");
        System.out.println("5. Add an internal note to a ticket");
        System.out.println("6. Generate a SLA report");
        System.out.println("7. Exit");
        
    }
}