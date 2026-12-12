package helpdesk.exception;

// throws when ticket id is searched but no ticket has the ID user has searched for

public class TicketNotFoundException extends Exception {

    public TicketNotFoundException(String message) {
        super(message);
    }
    
}
