package smartcampus.models;

import java.util.*;

public class ParkingArea {
    private String areaId;
    private List<ParkingSlot> slots;

    public ParkingArea(String areaId, int totalSlots) {
        this.areaId = areaId;
        this.slots = new ArrayList<>();
        for (int i = 1; i <= totalSlots; i++)
            this.slots.add(new ParkingSlot(i));
    }

    public List<ParkingSlot> getSlots() { return slots; }

    public ParkingSlot findAvailableSlot() {
        for (ParkingSlot s : slots)
            if (s.getState() == ParkingSlotState.AVAILABLE)
                return s;
        return null;
    }
}
