import java.util.*;

// ----------- RESERVATION (CONFIRMED BOOKING) -----------

class Reservation {
    private String reservationId;
    private String guestName;
    private String roomType;

    public Reservation(String reservationId, String guestName, String roomType) {
        this.reservationId = reservationId;
        this.guestName = guestName;
        this.roomType = roomType;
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

    public void display() {
        System.out.println("ID: " + reservationId +
                " | Guest: " + guestName +
                " | Room: " + roomType);
    }
}

// ----------- BOOKING HISTORY (DATA STORE) -----------

class BookingHistory {

    // Ordered storage (chronological)
    private List<Reservation> history = new ArrayList<>();

    // Add confirmed booking
    public void addReservation(Reservation reservation) {
        history.add(reservation);
    }

    // Retrieve all bookings (read-only access pattern)
    public List<Reservation> getAllReservations() {
        return history;
    }
}

// ----------- REPORTING SERVICE -----------

class BookingReportService {

    // Display full booking history
    public void displayAllBookings(List<Reservation> reservations) {
        System.out.println("\n--- Booking History ---\n");

        for (Reservation r : reservations) {
            r.display();
        }
    }

    // Generate summary report (count per room type)
    public void generateSummary(List<Reservation> reservations) {
        System.out.println("\n--- Booking Summary ---\n");

        Map<String, Integer> summary = new HashMap<>();

        for (Reservation r : reservations) {
            String type = r.getRoomType();
            summary.put(type, summary.getOrDefault(type, 0) + 1);
        }

        for (Map.Entry<String, Integer> entry : summary.entrySet()) {
            System.out.println(entry.getKey() + " Rooms Booked: " + entry.getValue());
        }
    }
}

// ----------- MAIN -----------

public class Uc8 {
    public static void main(String[] args) {

        // Initialize history
        BookingHistory history = new BookingHistory();

        // Simulate confirmed bookings (from UC6)
        history.addReservation(new Reservation("S-101", "Ashif", "Single"));
        history.addReservation(new Reservation("D-201", "Rahul", "Double"));
        history.addReservation(new Reservation("S-102", "Neha", "Single"));
        history.addReservation(new Reservation("SU-301", "Aman", "Suite"));

        // Reporting service
        BookingReportService reportService = new BookingReportService();

        // Admin views history
        reportService.displayAllBookings(history.getAllReservations());

        // Admin views summary report
        reportService.generateSummary(history.getAllReservations());
    }
}