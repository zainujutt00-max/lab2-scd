package smartcampus.models;

public class ParkingSlot {
    private int id;
    private ParkingSlotState state;

    public ParkingSlot(int id) {
        this.id = id;
        this.state = ParkingSlotState.AVAILABLE;
    }

    public int getId() { return id; }
    public ParkingSlotState getState() { return state; }
    public void setState(ParkingSlotState state) { this.state = state; }
}
