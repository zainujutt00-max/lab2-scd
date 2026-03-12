package smartcampus.services;

import smartcampus.models.*;
import java.util.*;

public class ParkingManager {
    private Map<String, ParkingArea> areas = new HashMap<>();
    private Map<Integer, Booking> bookings = new HashMap<>();
    private int bookingCounter = 1;

    public void addParkingArea(String id, int slots) {
        areas.put(id, new ParkingArea(id, slots));
    }

    public Booking bookSlot(User user, String areaId, int duration) {
        ParkingArea area = areas.get(areaId);
        ParkingSlot slot = area.findAvailableSlot();

        if (slot == null) return null;

        slot.setState(ParkingSlotState.RESERVED);

        Booking booking = new Booking(bookingCounter++, user, areaId, slot.getId(), duration);
        bookings.put(booking.getId(), booking);

        return booking;
    }

    public void updateSlotStatus(String areaId, int slotId, ParkingSlotState newState) {
        ParkingArea area = areas.get(areaId);
        area.getSlots().get(slotId - 1).setState(newState);
    }
}
