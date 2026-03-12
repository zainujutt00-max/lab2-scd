package smartcampus.sensors;

import smartcampus.models.ParkingSlotState;
import smartcampus.services.ParkingManager;

public class SlotSensor {
    private ParkingManager manager;

    public SlotSensor(ParkingManager manager) {
        this.manager = manager;
    }

    public void simulateOccupancy(String area, int slot) {
        manager.updateSlotStatus(area, slot, ParkingSlotState.OCCUPIED);
    }

    public void simulateFree(String area, int slot) {
        manager.updateSlotStatus(area, slot, ParkingSlotState.FREE);
    }
}
