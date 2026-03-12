package smartcampus.models;

public class Booking {
    private int id;
    private User user;
    private String areaId;
    private int slotId;
    private int durationHours;

    public Booking(int id, User user, String areaId, int slotId, int durationHours) {
        this.id = id;
        this.user = user;
        this.areaId = areaId;
        this.slotId = slotId;
        this.durationHours = durationHours;
    }

    public int getId() { return id; }
}
