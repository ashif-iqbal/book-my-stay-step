// Abstract Class
abstract class Room {
    protected int beds;
    protected double size;
    protected double price;

    public Room(int beds, double size, double price) {
        this.beds = beds;
        this.size = size;
        this.price = price;
    }

    // Abstract method
    public abstract void displayDetails();
}

// Single Room
class SingleRoom extends Room {

    public SingleRoom() {
        super(1, 200.0, 1000.0);
    }

    @Override
    public void displayDetails() {
        System.out.println("Single Room | Beds: " + beds +
                " | Size: " + size +
                " sqft | Price: " + price);
    }
}

// Double Room
class DoubleRoom extends Room {

    public DoubleRoom() {
        super(2, 350.0, 1800.0);
    }

    @Override
    public void displayDetails() {
        System.out.println("Double Room | Beds: " + beds +
                " | Size: " + size +
                " sqft | Price: " + price);
    }
}

// Suite Room
class SuiteRoom extends Room {

    public SuiteRoom() {
        super(3, 600.0, 3500.0);
    }

    @Override
    public void displayDetails() {
        System.out.println("Suite Room  | Beds: " + beds +
                " | Size: " + size +
                " sqft | Price: " + price);
    }
}

// Main Application
public class Main {
    public static void main(String[] args) {

        // Polymorphism (reference type = Room)
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static availability (simple variables)
        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        // Display details + availability
        single.displayDetails();
        System.out.println("Available: " + singleAvailable);
        System.out.println();

        doubleRoom.displayDetails();
        System.out.println("Available: " + doubleAvailable);
        System.out.println();

        suite.displayDetails();
        System.out.println("Available: " + suiteAvailable);
    }
}