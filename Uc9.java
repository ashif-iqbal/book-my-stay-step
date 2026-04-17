import java.util.*;

// ----------- CUSTOM EXCEPTIONS -----------

class InvalidRoomTypeException extends Exception {
    public InvalidRoomTypeException(String message) {
        super(message);
    }
}

class InsufficientInventoryException extends Exception {
    public InsufficientInventoryException(String message) {
        super(message);
    }
}

// ----------- RESERVATION -----------

class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

// ----------- INVENTORY -----------

class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 2);
        inventory.put("Double", 1);
        inventory.put("Suite", 1);
    }

    public boolean isValidRoomType(String type) {
        return inventory.containsKey(type);
    }

    public int getAvailability(String type) {
        return inventory.getOrDefault(type, 0);
    }

    public void decrement(String type) throws InsufficientInventoryException {
        int count = getAvailability(type);

        if (count <= 0) {
            throw new InsufficientInventoryException(
                    "No available rooms for type: " + type
            );
        }

        inventory.put(type, count - 1);
    }

    public void display() {
        System.out.println("\nInventory State:");
        for (Map.Entry<String, Integer> e : inventory.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ----------- VALIDATOR -----------

class InvalidBookingValidator {

    public void validate(Reservation r, RoomInventory inventory)
            throws InvalidRoomTypeException, InsufficientInventoryException {

        String type = r.getRoomType();

        // Validate room type
        if (!inventory.isValidRoomType(type)) {
            throw new InvalidRoomTypeException(
                    "Invalid room type: " + type
            );
        }

        // Validate availability
        if (inventory.getAvailability(type) <= 0) {
            throw new InsufficientInventoryException(
                    "No rooms available for type: " + type
            );
        }
    }
}

// ----------- BOOKING SERVICE -----------

class BookingService {

    private InvalidBookingValidator validator = new InvalidBookingValidator();

    public void processBooking(Reservation r, RoomInventory inventory) {

        try {
            // FAIL-FAST validation
            validator.validate(r, inventory);

            // If validation passes → safe to modify state
            inventory.decrement(r.getRoomType());

            // Simulate confirmation
            String roomId = r.getRoomType() + "-" + UUID.randomUUID().toString().substring(0, 5);

            System.out.println("Booking CONFIRMED for " + r.getGuestName());
            System.out.println("Room ID: " + roomId);

        } catch (InvalidRoomTypeException | InsufficientInventoryException e) {

            // Graceful failure
            System.out.println("Booking FAILED for " + r.getGuestName());
            System.out.println("Reason: " + e.getMessage());
        }
    }
}

// ----------- MAIN -----------

public class Uc9 {
    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingService service = new BookingService();

        // Test cases
        Reservation r1 = new Reservation("Ashif", "Single");
        Reservation r2 = new Reservation("Rahul", "InvalidType"); // invalid
        Reservation r3 = new Reservation("Neha", "Suite");
        Reservation r4 = new Reservation("Aman", "Suite"); // should fail (only 1)

        service.processBooking(r1, inventory);
        service.processBooking(r2, inventory);
        service.processBooking(r3, inventory);
        service.processBooking(r4, inventory);

        inventory.display();
    }
}