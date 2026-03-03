/**
 * Book My Stay App - Use Case 2
 * Demonstrates abstraction, inheritance, polymorphism,
 * and static availability handling in a single file.
 *
 * Version: 2.1 (Refactored Version)
 *
 * @author Aryan Singh
 * @version 2.1
 */

public class UseCase1HotelBookingApp{

    public static void main(String[] args) {

        System.out.println("===========================================");
        System.out.println("      Welcome to Book My Stay App");
        System.out.println("Hotel Booking Management System v2.1");
        System.out.println("Use Case 2: Basic Room Types & Static Availability");
        System.out.println("===========================================");

        // Polymorphism - referencing child objects using abstract type
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static availability variables
        int singleAvailability = 10;
        int doubleAvailability = 5;
        int suiteAvailability = 2;

        // Display Room Details
        displayRoomDetails(single, singleAvailability);
        displayRoomDetails(doubleRoom, doubleAvailability);
        displayRoomDetails(suite, suiteAvailability);

        System.out.println("\n===========================================");
        System.out.println("Application terminated successfully.");
    }

    // Helper method
    public static void displayRoomDetails(Room room, int availability) {
        System.out.println("\nRoom Type: " + room.getRoomType());
        System.out.println("Beds: " + room.getNumberOfBeds());
        System.out.println("Size: " + room.getSizeInSqFt() + " sq.ft");
        System.out.println("Price per Night: ₹" + room.getPricePerNight());
        System.out.println("Available Rooms: " + availability);
    }
}


/* ============================
   Abstract Room Class
   ============================ */
abstract class Room {

    private int numberOfBeds;
    private double sizeInSqFt;
    private double pricePerNight;

    public Room(int numberOfBeds, double sizeInSqFt, double pricePerNight) {
        this.numberOfBeds = numberOfBeds;
        this.sizeInSqFt = sizeInSqFt;
        this.pricePerNight = pricePerNight;
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public double getSizeInSqFt() {
        return sizeInSqFt;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public abstract String getRoomType();
}


/* ============================
   Single Room Class
   ============================ */
class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 180.0, 2500.0);
    }

    @Override
    public String getRoomType() {
        return "Single Room";
    }
}


/* ============================
   Double Room Class
   ============================ */
class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 300.0, 4500.0);
    }

    @Override
    public String getRoomType() {
        return "Double Room";
    }
}


/* ============================
   Suite Room Class
   ============================ */
class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 500.0, 8500.0);
    }

    @Override
    public String getRoomType() {
        return "Suite Room";
    }
}
