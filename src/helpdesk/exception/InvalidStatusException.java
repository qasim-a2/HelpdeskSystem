package helpdesk.exception;

// thrown when status isnt allowed. e.g. made up status or reopening closed ticket
public class InvalidStatusException extends Exception{

    public InvalidStatusException(String message) {
        super(message);
    }
    
}
