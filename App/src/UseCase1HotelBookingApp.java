/**
 * Book My Stay App - Use Case 3
 * Centralized Room Inventory Management using HashMap.
 *
 * This version replaces scattered availability variables
 * with a single centralized data structure.
 *
 * Version: 3.1 (Refactored Version)
 *
 * @author Aryan Singh
 * @version 3.1
 */

import java.util.HashMap;
import java.util.Map;

public class UseCase1HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("===========================================");
        System.out.println("      Welcome to Book My Stay App");
        System.out.println("Hotel Booking Management System v3.1");
        System.out.println("Use Case 3: Centralized Inventory");
        System.out.println("===========================================");

        // Initialize centralized inventory
        RoomInventory inventory = new RoomInventory();

        // Display initial inventory
        inventory.displayInventory();

        // Simulate booking update
        System.out.println("\nBooking 1 Single Room...");
        inventory.updateAvailability("Single Room", -1);

        // Display updated inventory
        inventory.displayInventory();

        System.out.println("\nApplication terminated successfully.");
    }
}


/* ==========================================
   Inventory Management Class
   ========================================== */
class RoomInventory {

    // Single Source of Truth
    private Map<String, Integer> availabilityMap;

    /**
     * Constructor initializes room availability.
     */
    public RoomInventory() {
        availabilityMap = new HashMap<>();

        // Register room types
        availabilityMap.put("Single Room", 10);
        availabilityMap.put("Double Room", 5);
        availabilityMap.put("Suite Room", 2);
    }

    /**
     * Retrieve availability for a specific room type.
     */
    public int getAvailability(String roomType) {
        return availabilityMap.getOrDefault(roomType, 0);
    }

    /**
     * Controlled update to room availability.
     * Negative value decreases count (booking).
     * Positive value increases count (cancellation).
     */
    public void updateAvailability(String roomType, int change) {

        if (availabilityMap.containsKey(roomType)) {
            int current = availabilityMap.get(roomType);
            int updated = current + change;

            if (updated >= 0) {
                availabilityMap.put(roomType, updated);
                System.out.println("Updated " + roomType + " availability to: " + updated);
            } else {
                System.out.println("Error: Cannot reduce below zero.");
            }
        } else {
            System.out.println("Error: Room type not found.");
        }
    }

    /**
     * Display entire inventory state.
     */
    public void displayInventory() {
        System.out.println("\nCurrent Inventory Status:");
        for (Map.Entry<String, Integer> entry : availabilityMap.entrySet()) {
            System.out.println(entry.getKey() + " -> Available: " + entry.getValue());
        }
    }
}