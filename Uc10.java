import java.util.*;

// ----------- RESERVATION -----------

class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;
    private boolean active;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
        this.active = true;
    }

    public String getReservationId() {
        return reservationId;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }

    public boolean isActive() {
        return active;
    }

    public void cancel() {
        this.active = false;
    }

    public void display() {
        System.out.println("ID: " + reservationId +
                " | Guest: " + guestName +
                " | Room: " + roomType +
                " | Status: " + (active ? "ACTIVE" : "CANCELLED"));
    }
}

// ----------- INVENTORY -----------

class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 1);
        inventory.put("Double", 1);
        inventory.put("Suite", 1);
    }

    public void increment(String type) {
        inventory.put(type, inventory.getOrDefault(type, 0) + 1);
    }

    public void display() {
        System.out.println("\nInventory State:");
        for (Map.Entry<String, Integer> e : inventory.entrySet()) {
            System.out.println(e.getKey() + " → " + e.getValue());
        }
    }
}

// ----------- BOOKING HISTORY -----------

class BookingHistory {
    private Map<String, Reservation> reservations = new HashMap<>();

    public void addReservation(Reservation r) {
        reservations.put(r.getReservationId(), r);
    }

    public Reservation getReservation(String id) {
        return reservations.get(id);
    }

    public void displayAll() {
        System.out.println("\nBooking History:");
        for (Reservation r : reservations.values()) {
            r.display();
        }
    }
}

// ----------- CANCELLATION SERVICE -----------

class CancellationService {

    // Stack to track released room IDs (LIFO rollback)
    private Stack<String> rollbackStack = new Stack<>();

    public void cancelBooking(String reservationId,
                              BookingHistory history,
                              RoomInventory inventory) {

        System.out.println("\nProcessing cancellation for ID: " + reservationId);

        Reservation r = history.getReservation(reservationId);

        // Validation
        if (r == null) {
            System.out.println("Cancellation FAILED: Reservation does not exist.");
            return;
        }

        if (!r.isActive()) {
            System.out.println("Cancellation FAILED: Already cancelled.");
            return;
        }

        // Step 1: Push to rollback stack
        rollbackStack.push(r.getReservationId());

        // Step 2: Restore inventory
        inventory.increment(r.getRoomType());

        // Step 3: Mark reservation cancelled
        r.cancel();

        // Confirmation
        System.out.println("Cancellation SUCCESS for " + r.getGuestName());
    }

    public void displayRollbackStack() {
        System.out.println("\nRollback Stack (recent cancellations): " + rollbackStack);
    }
}

// ----------- MAIN -----------

public class Uc10 {
    public static void main(String[] args) {

        // Initialize components
        RoomInventory inventory = new RoomInventory();
        BookingHistory history = new BookingHistory();
        CancellationService service = new CancellationService();

        // Simulate confirmed bookings (from UC6/UC8)
        Reservation r1 = new Reservation("R1", "Ashif", "Single");
        Reservation r2 = new Reservation("R2", "Rahul", "Suite");

        history.addReservation(r1);
        history.addReservation(r2);

        // Perform cancellations
        service.cancelBooking("R1", history, inventory);
        service.cancelBooking("R1", history, inventory); // duplicate cancel
        service.cancelBooking("R3", history, inventory); // invalid ID

        // Display system state
        history.displayAll();
        inventory.display();
        service.displayRollbackStack();
    }
}