import java.util.Scanner;

// Interface defining the required methods
interface ParkingCharge {
    double calculateCharge();

    void displayParkingDetails();
}

// Base class for vehicle details
class VehicleParking {
    protected String vehicleNumber;
    protected String vehicleType;
    protected double parkingHours;

    public VehicleParking(String vehicleNumber, String vehicleType, double parkingHours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.parkingHours = parkingHours;
    }
}

// Derived class for Two-Wheelers
class TwoWheeler extends VehicleParking implements ParkingCharge {

    public TwoWheeler(String vehicleNumber, double parkingHours) {
        super(vehicleNumber, "Two Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 20;
        } else {
            // Rs. 20/hr for first 2 hours + Rs. 10/hr for additional hours
            return (2 * 20) + ((parkingHours - 2) * 10);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Parking Hours : " + parkingHours + " hrs");
        System.out.println("Total Charge : Rs. " + calculateCharge());
        System.out.println("----------------------------------------");
    }
}

// Derived class for Four-Wheelers
class FourWheeler extends VehicleParking implements ParkingCharge {

    public FourWheeler(String vehicleNumber, double parkingHours) {
        super(vehicleNumber, "Four Wheeler", parkingHours);
    }

    @Override
    public double calculateCharge() {
        if (parkingHours <= 2) {
            return parkingHours * 50;
        } else {
            // Rs. 50/hr for first 2 hours + Rs. 30/hr for additional hours
            return (2 * 50) + ((parkingHours - 2) * 30);
        }
    }

    @Override
    public void displayParkingDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Vehicle Number : " + vehicleNumber);
        System.out.println("Vehicle Type : " + vehicleType);
        System.out.println("Parking Hours : " + parkingHours + " hrs");
        System.out.println("Total Charge : Rs. " + calculateCharge());
        System.out.println("----------------------------------------");
    }
}

// Main class to demonstrate execution and runtime polymorphism
public class ParkingDemo {
    public static void main(String[] args) {
        // Interface reference used for runtime polymorphism
        ParkingCharge chargeRef;

        // Creating instances of TwoWheeler and FourWheeler
        TwoWheeler bike = new TwoWheeler("KA-01-AB-1234", 4);
        FourWheeler car = new FourWheeler("KA-05-XY-9876", 3.5);

        System.out.println("=== PARKING SYSTEM DEMO (Polymorphism) ===");

        // Interface reference pointing to TwoWheeler object
        chargeRef = bike;
        chargeRef.displayParkingDetails();

        // Interface reference pointing to FourWheeler object
        chargeRef = car;
        chargeRef.displayParkingDetails();
    }
}