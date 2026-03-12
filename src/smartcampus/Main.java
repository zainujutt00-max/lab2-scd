package smartcampus;

import smartcampus.models.*;
import smartcampus.services.*;
import smartcampus.sensors.*;

public class Main {
    public static void main(String[] args) {
        ParkingManager manager = new ParkingManager();
        manager.addParkingArea("A1", 5);

        User s1 = new Student(1, "Ali");
        Booking b = manager.bookSlot(s1, "A1", 2);

        System.out.println("Booked Slot ID: " + b.getId());

        SlotSensor sensor = new SlotSensor(manager);
        sensor.simulateOccupancy("A1", 1);

        System.out.println("Slot 1 is now OCCUPIED");
    }
}
