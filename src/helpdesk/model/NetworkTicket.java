package helpdesk.model;

// a ticket for a networking problem; inherits everything from ticket
// adds affected user count
public class NetworkTicket extends Ticket {

    private int usersAffected;

    public NetworkTicket(int id, String customername, String description, String priority, int usersAffected) {
        super(id, customername, description, priority);
        this.usersAffected = usersAffected;
    }

    public int getUsersAffected() {
        return usersAffected;

    }

    @Override
    public String getType() {
        return "Network";

    }

    // 5 or more users affected means shared equipment has failed, so its Critical
    @Override
    public String getPriority() {
        if (usersAffected >= 5) {
            return "Critical";
        }
        return super.getPriority();
    }

}
