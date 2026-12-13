package helpdesk.model;

// ticket for physical device; inherits everything from ticket
// adds asset tag plus extra time for site visit
public class HardwareTicket extends Ticket {

    private String assetTag;

    public HardwareTicket(int id, String customerName, String description, String priority, String assetTag) {
        super(id, customerName, description, priority);
        this.assetTag = assetTag;
    }

    public String getAssetTag() {
        return assetTag;
    }

    @Override
    public String getType() {
        return "Hardware";

    }

    // hardware tickets need extra time because a site visit is needed to complete
    @Override
    public int getTargetHours() {
        return super.getTargetHours() + 8;
    }

}
