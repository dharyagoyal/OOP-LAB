import java.util.InputMismatchException;
import java.util.Scanner;

// Custom exception for already booked seats
class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String message) {
        super(message);
    }
}

// Reservation class to manage seat status and booking logic
class Reservation {
    private final boolean[] seats;
    private final int totalSeats;

    public Reservation(int totalSeats) {
        this.totalSeats = totalSeats;
        this.seats = new boolean[totalSeats + 1]; // 1-indexed for convenience
    }

    public void reserveSeat(int seatNumber) throws SeatAlreadyBookedException, IllegalArgumentException {
        // 1. Validate seat range
        if (seatNumber < 1 || seatNumber > totalSeats) {
            throw new IllegalArgumentException("Invalid seat number! Please choose a seat between 1 and " + totalSeats + ".");
        }

        // 3. Check if seat is already booked
        if (seats[seatNumber]) {
            throw new SeatAlreadyBookedException("Seat " + seatNumber + " is already booked!");
        }

        // Book the seat
        seats[seatNumber] = true;
        System.out.println("Success: Seat " + seatNumber + " has been successfully reserved.");
    }
}

// Main class to demonstrate execution and exception handling
public class RailwayReservation {
    public static void main(String[] args) {
        System.out.println("Name - Dharya Goyal\nUSN - 1BM25CS112");
        Scanner scanner = new Scanner(System.in);
        Reservation system = new Reservation(10); // 10 seats available (1 to 10)
        while(true) 
        {
           System.out.println("=== RAILWAY RESERVATION SYSTEM ===");
           System.out.print("Enter seat number to reserve (1-10), 0 to exit: ");
   
           try {
               // 2. Read user input
               int seatNumber = scanner.nextInt();
               if(seatNumber == 0) {
                  break;
               }
               system.reserveSeat(seatNumber);
   
           } 
           // 4. Multiple catch clauses
           catch (InputMismatchException e) {
               // Handles incorrect user input (e.g., entering text instead of an integer)
               System.err.println("Error: Invalid input type. Please enter a valid numerical seat number.");
           } 
           catch (IllegalArgumentException e) {
               // Handles invalid seat numbers (out of range)
               System.err.println("Error: " + e.getMessage());
           } 
           catch (SeatAlreadyBookedException e) {
               // Handles custom exception when seat is already booked
               System.err.println("Error: " + e.getMessage());
           } 
           // 5. Finally block to display transaction completion status
           finally {
               System.out.println("\n[Transaction Status]: Reservation attempt process completed.");
           }
        }
    }
}