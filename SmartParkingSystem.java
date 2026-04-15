import java.util.*;

// Abstract class
abstract class Vehicle {
    private String vehicleNumber;
    private int entryTime;

    public Vehicle(String vehicleNumber, int entryTime) {
        this.vehicleNumber = vehicleNumber;
        this.entryTime = entryTime;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public int getEntryTime() {
        return entryTime;
    }

    public abstract double calculateFee(int exitTime);
}

// Car class
class Car extends Vehicle {
    public Car(String vehicleNumber, int entryTime) {
        super(vehicleNumber, entryTime);
    }

    public double calculateFee(int exitTime) {
        return (exitTime - getEntryTime()) * 50;
    }
}

// Bike class
class Bike extends Vehicle {
    public Bike(String vehicleNumber, int entryTime) {
        super(vehicleNumber, entryTime);
    }

    public double calculateFee(int exitTime) {
        return (exitTime - getEntryTime()) * 20;
    }
}

// Truck class
class Truck extends Vehicle {
    public Truck(String vehicleNumber, int entryTime) {
        super(vehicleNumber, entryTime);
    }

    public double calculateFee(int exitTime) {
        return (exitTime - getEntryTime()) * 100;
    }
}

// Bicycle class
class Bicycle extends Vehicle {
    public Bicycle(String vehicleNumber, int entryTime) {
        super(vehicleNumber, entryTime);
    }

    public double calculateFee(int exitTime) {
        return (exitTime - getEntryTime()) * 10;
    }
}

// Parking System with Slots
class ParkingSystem {
    private HashMap<Integer, Vehicle> slots;
    private int capacity;

    public ParkingSystem(int capacity) {
        this.capacity = capacity;
        slots = new HashMap<>();
    }

    // Park vehicle
    public void parkVehicle(Vehicle v) {
        if (slots.size() >= capacity) {
            System.out.println("Parking Full!");
            return;
        }

        for (int i = 1; i <= capacity; i++) {
            if (!slots.containsKey(i)) {
                slots.put(i, v);
                System.out.println("Vehicle parked at Slot " + i);
                return;
            }
        }
    }

    // Remove vehicle by slot
    public void removeVehicle(int slotNumber, int exitTime) {
        if (!slots.containsKey(slotNumber)) {
            System.out.println("Invalid slot or already empty!");
            return;
        }

        Vehicle v = slots.get(slotNumber);
        double fee = v.calculateFee(exitTime);

        System.out.println("Vehicle Number: " + v.getVehicleNumber());
        System.out.println("Parking Fee: Rs " + fee);

        slots.remove(slotNumber);
    }

    // Display vehicles
    public void displayVehicles() {
        if (slots.isEmpty()) {
            System.out.println("No vehicles parked.");
            return;
        }

        System.out.println("\n--- Parked Vehicles ---");
        for (Map.Entry<Integer, Vehicle> entry : slots.entrySet()) {
            System.out.println("Slot " + entry.getKey() +
                    " → " + entry.getValue().getVehicleNumber() +
                    " | Entry Time: " + entry.getValue().getEntryTime());
        }

        System.out.println("Available Slots: " + (capacity - slots.size()));
    }
}

// Main class
public class SmartParkingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ParkingSystem parking = new ParkingSystem(5);

        while (true) {
            System.out.println("\n--- SMART PARKING SYSTEM ---");
            System.out.println("1. Park Vehicle");
            System.out.println("2. Remove Vehicle");
            System.out.println("3. Display Vehicles");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter Vehicle Type:");
                    System.out.println("1.Car  2.Bike  3.Truck  4.Bicycle");
                    int type = sc.nextInt();

                    System.out.print("Enter Vehicle Number: ");
                    String number = sc.next();

                    System.out.print("Enter Entry Time (am/pm in hours): ");
                    int entryTime = sc.nextInt();

                    Vehicle v = null;

                    if (type == 1)
                        v = new Car(number, entryTime);
                    else if (type == 2)
                        v = new Bike(number, entryTime);
                    else if (type == 3)
                        v = new Truck(number, entryTime);
                    else if (type == 4)
                        v = new Bicycle(number, entryTime);
                    else {
                        System.out.println("Invalid type!");
                        break;
                    }

                    parking.parkVehicle(v);
                    break;

                case 2:
                    System.out.print("Enter Slot Number: ");
                    int slot = sc.nextInt();

                    System.out.print("Enter Exit Time (am/pm in hours): ");
                    int exitTime = sc.nextInt();

                    parking.removeVehicle(slot, exitTime);
                    break;

                case 3:
                    parking.displayVehicles();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}


