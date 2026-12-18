# Object-Oriented Programming with Java — Lab Report

**USN:** `1BM25CS112` | **Name:** Dharya Goyal

Download the Word document version of this report: **[OOP_Lab_Programs.docx](./OOP_Lab_Programs.docx)**

## Index

| # | Program | Source | Output |
|---|---|---|---|
| 1 | [Program 1: Student Details](#program-1-student-details) | [`Student.java`](StudentDetails/Student.java) | [Screenshot](StudentDetails/Student%20Output.png) |
| 2 | [Program 2: Books Management System](#program-2-books-management-system) | [`BookStore.java`](BooksManagementSystem/BookStore.java) | [Screenshot](BooksManagementSystem/BooksManagementSystem%20Output.png) |
| 3a | [Program 3(a): Energy Source Efficiency](#program-3a-energy-source-efficiency) | [`Energy.java`](EnergyEfficiency/Energy.java) | [Screenshot](EnergyEfficiency/Energy%20Output.png) |
| 3b | [Program 3(b): Parking Charge System](#program-3b-parking-charge-system) | [`ParkingDemo.java`](ParkingCharge/ParkingDemo.java) | [Screenshot](ParkingCharge/ParkingCharge%20Output.png) |
| 4 | [Program 4: Packages (`transaction` & `reports`)](#program-4-packages-transaction-reports) | [`Account.java`](BankTransactionSystem/transaction/Account.java), [`ReportGenerator.java`](BankTransactionSystem/reports/ReportGenerator.java), [`MainApp.java`](BankTransactionSystem/MainApp.java) | [Screenshot](BankTransactionSystem/BankTransactionSystem%20Output.png) |
| 5 | [Program 5: Railway Reservation System](#program-5-railway-reservation-system) | [`RailwayReservation.java`](RailwayReservationSystem/RailwayReservation.java) | [Screenshot](RailwayReservationSystem/RailwayReservation%20Output.png) |
| 8 | [Program 8: Student Email String Operations](#program-8-student-email-string-operations) | [`StudentEmailOperations.java`](StringOperations/StudentEmailOperations.java) | [Screenshot](StringOperations/StringOperations%20Output.png) |
| 9 | [Program 9: Bus Reservation System (Multithreading)](#program-9-bus-reservation-system-multithreading) | [`BusReservationDemo.java`](BusReservationSystem/BusReservationDemo.java) | [Screenshot](BusReservationSystem/BusReservation%20Output.png) |
| 10 | [Program 10: Online Examination Result System (Enums & Autoboxing)](#program-10-online-examination-result-system-enums-autoboxing) | [`ExamResultSystem.java`](ExamResultSystem/ExamResultSystem.java) | [Screenshot](ExamResultSystem/ExamResultSystem%20Output.png) |
| 11 | [Program 11: Hospital Patient Record System (Generics)](#program-11-hospital-patient-record-system-generics) | [`HospitalPatientSystem.java`](HospitalPatientSystem/HospitalPatientSystem.java) | [Screenshot](HospitalPatientSystem/HospitalPatientSystem%20Output.png) |
| 12a | [Program 12(a): Bus Route Management System (LinkedList)](#program-12a-bus-route-management-system-linkedlist) | [`BusRouteSystem.java`](BusRouteSystem/BusRouteSystem.java) | [Screenshot](BusRouteSystem/BusRouteSystem%20Output.png) |
| 12b | [Program 12(b): College Placement Registration System (ArrayList & HashMap)](#program-12b-college-placement-registration-system-arraylist-hashmap) | [`PlacementRegistrationSystem.java`](PlacementRegistrationSystem/PlacementRegistrationSystem.java) | [Screenshot](PlacementRegistrationSystem/PlacementRegistrationSystem%20Output.png) |

---

## Program 1: Student Details

### Question

Develop a Java program to create a class `Student` with members `USN` and `Name`. Include methods to accept and display student details. Create multiple student objects and display their information.

### Java Code

**File:** [`StudentDetails/Student.java`](StudentDetails/Student.java)

```java
import java.util.*;

public class Student{
   int usn;
   String name;
   
   void accept(){
      Scanner sc = new Scanner(System.in);
      System.out.print("Enter USN : ");
      usn = sc.nextInt();
      sc.nextLine();
      System.out.print("Enter Name : ");
      name = sc.nextLine();
   }
   
   void display(){
      System.out.println("Name : " + name + "\nUSN : " + usn + "\n");
   }
   
   // public static void main(String args[]){
//       Student[] s = new Student[3];
//       
//       for(int i = 0; i < 3; i++){
//          s[i] = new Student();
//          s[i].accept();
//       }
//       
//       for(int i = 0; i < 3; i++){
//          s[i].display();
//       }
//    }
   
   public static void main(String args[]){
      System.out.println("Name - Dharya Goyal\nUSN - 1BM25CS112");
      
      Student s1 = new Student();
      Student s2 = new Student();
      Student s3 = new Student();
      
      s1.accept();  
      s2.accept();    
      s3.accept();
      
      s1.display();
      s2.display();
      s3.display();
   }
}
```

### Output

![Program 1: Student Details Output](StudentDetails/Student%20Output.png)

---

## Program 2: Books Management System

### Question

Develop a Java program to create a class `Book` with members `Book ID`, `Title`, `Author`, and `Price`. Use a constructor to initialize the details. Include methods to display book information, overload `search()` to search by Book ID and Title, and create a method that accepts another `Book` object and returns the costlier book. Use a static member to maintain the total number of books created. In the main class, create multiple book objects and demonstrate all the operations.

### Java Code

**File:** [`BooksManagementSystem/BookStore.java`](BooksManagementSystem/BookStore.java)

```java
import java.util.Objects;

// Book class representing individual book records
class Book {
    // Member variables
    private int bookId;
    private String title;
    private String author;
    private double price;

    // Static member to maintain the total number of books created
    private static int totalBooks = 0;

    // Constructor to initialize book details
    public Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        totalBooks++; // Increment static counter whenever a new Book object is instantiated
    }

    // Method to display book information
    public void displayBook() {
        System.out.println("----------------------------------------");
        System.out.println("Book ID : " + bookId);
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : Rs. " + price);
        System.out.println("----------------------------------------");
    }

    // Overloaded search method 1: Search by Book ID
    public boolean search(int id) {
        return this.bookId == id;
    }

    // Overloaded search method 2: Search by Title (case-insensitive)
    public boolean search(String title) {
        return this.title.equalsIgnoreCase(title);
    }

    // Method that accepts another Book object and returns the costlier book
    public Book getCostlierBook(Book otherBook) {
        if (this.price >= otherBook.price) {
            return this;
        } else {
            return otherBook;
        }
    }

    // Static getter for total number of books created
    public static int getTotalBooks() {
        return totalBooks;
    }

    // Getters for display helper
    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }
}

// Main class to demonstrate all operations
public class BookStore {
    public static void main(String[] args) {
        // Creating multiple Book objects
        Book b1 = new Book(101, "The C Programming Language", "Kernighan & Ritchie", 450.0);
        Book b2 = new Book(102, "Java: The Complete Reference", "Herbert Schildt", 850.50);
        Book b3 = new Book(103, "Clean Code", "Robert C. Martin", 620.0);

        System.out.println("=== ALL BOOK DETAILS ===");
        b1.displayBook();
        b2.displayBook();
        b3.displayBook();

        // 1. Static Member Demonstration
        System.out.println("Total Books Created: " + Book.getTotalBooks());
        System.out.println();

        // 2. Overloaded Search Demonstration
        System.out.println("=== SEARCH DEMONSTRATION ===");

        // Search by Book ID
        int searchId = 102;
        System.out.println("Searching for Book ID " + searchId + "...");
        if (b2.search(searchId)) {
            System.out.println("Match Found:");
            b2.displayBook();
        } else {
            System.out.println("Book with ID " + searchId + " not found.");
        }

        // Search by Title
        String searchTitle = "Clean Code";
        System.out.println("Searching for Title \"" + searchTitle + "\"...");
        if (b3.search(searchTitle)) {
            System.out.println("Match Found:");
            b3.displayBook();
        } else {
            System.out.println("Book with title \"" + searchTitle + "\" not found.");
        }

        // 3. Object Comparison Demonstration (Costlier Book)
        System.out.println("=== COSTLIER BOOK COMPARISON ===");
        System.out.println("Comparing \"" + b1.getTitle() + "\" (Rs. " + b1.getPrice() +
                ") and \"" + b2.getTitle() + "\" (Rs. " + b2.getPrice() + ")");

        Book costlier = b1.getCostlierBook(b2);
        System.out.println("\nThe costlier book is:");
        costlier.displayBook();
    }
}
```

### Output

![Program 2: Books Management System Output](BooksManagementSystem/BooksManagementSystem%20Output.png)

---

## Program 3(a): Energy Source Efficiency

### Question

a) Develop a Java program to create an abstract class `Energy Source` with members `Source ID`, `Source Name`, and `Energy Generated` (in kWh). Include an abstract method `calculateEfficiency()`. Derive the classes `Solar Energy` and `Wind Energy` from `Energy Source` and implement the method based on the following criteria: For Solar Energy, efficiency is calculated as `(Energy Generated / 5000) * 100`. For Wind Energy, efficiency is calculated as `(Energy Generated / 8000) * 100`. Display source details and efficiency percentage. Demonstrate dynamic method dispatch using an `Energy Source` reference.

### Java Code

**File:** [`EnergyEfficiency/Energy.java`](EnergyEfficiency/Energy.java)

```java
abstract class EnergySource{
   int source_id;
   String source_name;
   float energy_generated;
   
   abstract void calc_efficiency();
   
   void display(){
      System.out.println();
      System.out.println("Source ID = " + source_id);
      System.out.println("Source Name = " + source_name);
      System.out.println("Energy Generated in kWh = " + energy_generated);
   }
   
}

public class Energy{
   public static void main(String agrs[]){
      System.out.println("Name - Dharya Goyal\nUSN - 1BM25CS112");
      EnergySource e1 = new SolarEnergy(123, "Hybrid", 500);
      EnergySource e2 = new WindEnergy(456, "Standard", 500);
      e1.display();
      e1.calc_efficiency();
      e2.display();
      e2.calc_efficiency();
   }
}

class SolarEnergy extends EnergySource{
   SolarEnergy(int sid, String sname, float egen){
      source_id = sid;
      source_name = sname;
      energy_generated = egen;
   }
   
   void calc_efficiency(){
      float eff = (energy_generated / 5000) * 100;
      System.out.println("Efficiency Percentage = " + eff);
   }
}

class WindEnergy extends EnergySource{
   WindEnergy(int sid, String sname, float egen){
      source_id = sid;
      source_name = sname;
      energy_generated = egen;
   }
   
   void calc_efficiency(){
      float eff = (energy_generated / 8000) * 100;
      System.out.println("Efficiency Percentage = " + eff);
   }
}
```

### Output

![Program 3(a): Energy Source Efficiency Output](EnergyEfficiency/Energy%20Output.png)

---

## Program 3(b): Parking Charge System

### Question

b) Develop a Java program to create an interface `Parking Charge` containing the methods `calculateCharge()` and `displayParkingDetails()`. Create a class `Vehicle Parking` with members `Vehicle Number`, `Vehicle Type`, and `Parking Hours`. Derive the classes `Two Wheeler` and `Four Wheeler` from `Vehicle Parking` and implement the interface. Calculate the parking charge as follows: For Two Wheeler, charge Rs. 20 per hour for the first two hours and Rs. 10 per hour for each additional hour. For Four Wheeler, charge Rs. 50 per hour for the first two hours and Rs. 30 per hour for each additional hour. Display vehicle details and total parking charge. Demonstrate runtime polymorphism using a `Parking Charge` reference.

### Java Code

**File:** [`ParkingCharge/ParkingDemo.java`](ParkingCharge/ParkingDemo.java)

```java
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
```

### Output

![Program 3(b): Parking Charge System Output](ParkingCharge/ParkingCharge%20Output.png)

---

## Program 4: Packages (`transaction` & `reports`)

### Question

Develop a Java program to create a package `transaction` containing a class `Account` with members `Account Number` and `Balance`. Include methods for deposit and withdrawal. Create another package `reports` containing a class to generate transaction reports. Import both packages into a main application.

### Java Code

**File:** [`BankTransactionSystem/transaction/Account.java`](BankTransactionSystem/transaction/Account.java)

```java
package transaction;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Account {
    private String accountNumber;
    private double balance;
    private List<String> transactionHistory;

    public Account(String accountNumber, double initialBalance) {
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        this.transactionHistory.add(String.format("Account opened with initial balance: %.2f", initialBalance));
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive.");
            return;
        }
        balance += amount;
        String entry = String.format("Deposited: %.2f | Balance: %.2f", amount, balance);
        transactionHistory.add(entry);
        System.out.println("Successfully deposited " + String.format("%.2f", amount));
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance! Available balance: " + String.format("%.2f", balance));
            return;
        }
        balance -= amount;
        String entry = String.format("Withdrawn: %.2f | Balance: %.2f", amount, balance);
        transactionHistory.add(entry);
        System.out.println("Successfully withdrawn " + String.format("%.2f", amount));
    }
}
```

**File:** [`BankTransactionSystem/reports/ReportGenerator.java`](BankTransactionSystem/reports/ReportGenerator.java)

```java
package reports;

import transaction.Account;
import java.util.List;

public class ReportGenerator {
    public void generateReport(Account account) {
        System.out.println("\n========================================");
        System.out.println("          TRANSACTION REPORT            ");
        System.out.println("========================================");
        System.out.println("Account Number : " + account.getAccountNumber());
        System.out.printf("Current Balance: %.2f%n", account.getBalance());
        System.out.println("----------------------------------------");
        System.out.println("Transaction History:");

        List<String> history = account.getTransactionHistory();
        if (history.isEmpty()) {
            System.out.println("  No transactions recorded.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.printf("  %d. %s%n", i + 1, history.get(i));
            }
        }
        System.out.println("========================================\n");
    }
}
```

**File:** [`BankTransactionSystem/MainApp.java`](BankTransactionSystem/MainApp.java)

```java
import transaction.Account;
import reports.ReportGenerator;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Account Number: ");
        String accNumber = scanner.nextLine().trim();

        System.out.print("Enter Initial Balance: ");
        double initialBalance = scanner.nextDouble();

        Account account = new Account(accNumber, initialBalance);
        ReportGenerator reportGenerator = new ReportGenerator();

        int choice;
        do {
            System.out.println("\n--- Bank Transaction Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Generate Transaction Report");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = scanner.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 2:
                    System.out.print("Enter withdrawal amount: ");
                    double withdrawAmount = scanner.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 3:
                    System.out.printf("Current Balance: %.2f%n", account.getBalance());
                    break;
                case 4:
                    reportGenerator.generateReport(account);
                    break;
                case 5:
                    System.out.println("Exiting application. Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);

        scanner.close();
    }
}
```

### Output

![Program 4: Packages (`transaction` & `reports`) Output](BankTransactionSystem/BankTransactionSystem%20Output.png)

---

## Program 5: Railway Reservation System

### Question

Develop a Java program to create a class `Reservation` in Railway Reservation Management System with methods to reserve seats. The application should:
- Handle invalid seat numbers.
- Handle incorrect user input.
- Throw a custom exception `Seat Already Booked Exception`.
- Use multiple `catch` clauses.
- Use `finally` to display transaction completion status.

### Java Code

**File:** [`RailwayReservationSystem/RailwayReservation.java`](RailwayReservationSystem/RailwayReservation.java)

```java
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
```

### Output

![Program 5: Railway Reservation System Output](RailwayReservationSystem/RailwayReservation%20Output.png)

---

## Program 8: Student Email String Operations

### Question

Develop a Java program to accept a student's email address and perform the following string operations:
- Determine and display the length of the email address.
- Extract and display the username (the part of the email address before the `@` symbol).
- Extract and display the domain name (the part of the email address after the `@` symbol) and compare it with the valid domain `"bmsce.ac.in"` to verify whether the email belongs to the institution.
- Convert the complete email address to lowercase and display the modified string.
- Check whether the email address starts with a given prefix (such as a student registration number) and display an appropriate message.
- Check whether the email address ends with the valid domain `"bmsce.ac.in"` and display the result.
- Replace the domain `"bmsce.ac.in"` with `"cse.bmsce.ac.in"` and display the updated email address.
- Check whether the email address contains a specific character or sequence (such as `"cse"` or `"2025"`) and display the result.
- Remove any leading or trailing spaces in the entered email address and display the trimmed email using an appropriate string method.
- Compare two email addresses entered by the user and display whether they are identical, ignoring case differences.

### Java Code

**File:** [`StringOperations/StudentEmailOperations.java`](StringOperations/StudentEmailOperations.java)

```java
import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Accepting the student's email address (using nextLine to preserve
        // leading/trailing spaces for step 9)
        System.out.print("Enter the student's email address: ");
        String rawEmail = scanner.nextLine();

        // 9. Remove leading or trailing spaces using trim()
        // (Trimming early so subsequent checks work cleanly, while displaying raw vs
        // trimmed)
        String trimmedEmail = rawEmail.trim();
        System.out.println("\n--- String Operations Results ---");
        System.out.println("9. Trimmed Email: '" + trimmedEmail + "'");

        // 1. Determine and display the length of the email address
        int length = trimmedEmail.length();
        System.out.println("1. Length of the email address: " + length);

        // Basic validation to ensure '@' exists before extracting username and domain
        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {

            // 2. Extract and display the username (before @)
            String username = trimmedEmail.substring(0, atIndex);
            System.out.println("2. Extracted Username: " + username);

            // 3. Extract and display the domain name (after @) and verify with
            // "bmsce.ac.in"
            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("3. Extracted Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println(" -> Verification: Valid BMSCE institutional email.");
            } else {
                System.out.println(" -> Verification: Does NOT belong to bmsce.ac.in.");
            }
        } else {
            System.out.println("2 & 3. Invalid email format (missing or misplaced '@' symbol).");
        }

        // 4. Convert the complete email address to lowercase
        String lowerCaseEmail = trimmedEmail.toLowerCase();
        System.out.println("4. Lowercase Email: " + lowerCaseEmail);

        // 5. Check whether the email starts with a given prefix
        System.out.print("\nEnter a prefix to check (e.g., USN/registration number): ");
        String prefix = scanner.nextLine();
        if (lowerCaseEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("5. Prefix Check: The email starts with '" + prefix + "'.");
        } else {
            System.out.println("5. Prefix Check: The email does NOT start with '" + prefix + "'.");
        }

        // 6. Check whether the email ends with "bmsce.ac.in"
        boolean endsWithDomain = lowerCaseEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with 'bmsce.ac.in': " + endsWithDomain);

        // 7. Replace "bmsce.ac.in" with "cse.bmsce.ac.in"
        String updatedEmail = lowerCaseEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated Email (Domain Replaced): " + updatedEmail);

        // 8. Check whether the email contains a specific character or sequence
        System.out.print("\nEnter a character or sequence to search for (e.g., 'cse' or '2025'): ");
        String sequence = scanner.nextLine();
        boolean containsSeq = lowerCaseEmail.contains(sequence.toLowerCase());
        System.out.println("8. Contains '" + sequence + "': " + containsSeq);

        // 10. Compare two email addresses ignoring case differences
        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Comparison Result: Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. Comparison Result: The two email addresses are different.");
        }

        scanner.close();
    }
}
```

### Output

![Program 8: Student Email String Operations Output](StringOperations/StringOperations%20Output.png)

---

## Program 9: Bus Reservation System (Multithreading)

### Question

Develop a Java program to simulate a Bus Reservation System where multiple customers attempt to book the same seat simultaneously. Create a class `Bus Reservation` to maintain seat details and demonstrate the occurrence of a race condition when synchronization is not used and how synchronization ensures safe access to the shared resource.

### Java Code

**File:** [`BusReservationSystem/BusReservationDemo.java`](BusReservationSystem/BusReservationDemo.java)

```java
class BusReservation {
   private boolean isBooked = false;
   
   // Unsynchronized
   public void bookSeatUnsafe(String customer) {
      if(!isBooked) {
         try{Thread.sleep(100);} 
         catch(InterruptedException e) {}
         isBooked = true;
         System.out.println(customer + ":BOOKING SUCCESS (Seat 1A)");
      } else {
         System.out.println(customer +":BOOKING FAILED (Seat Already Booked)");
      }
   }
   
   // Synchronized
   public synchronized void bookSeatSafe(String customer) {
      if(!isBooked) {
         try{Thread.sleep(100);} 
         catch(InterruptedException e) {}
         isBooked = true;
         System.out.println(customer + ":BOOKING SUCCESS (Seat 1A)");
      } else {
         System.out.println(customer +":BOOKING FAILED (Seat Already Booked)");
      }
   }  
}

public class BusReservationDemo {
   public static void main(String args[]) throws InterruptedException {
      System.out.println("---Without Synchronization---");
      BusReservation unsafeBus = new BusReservation();
      Thread t1 = new Thread(() -> unsafeBus.bookSeatUnsafe("Alice"));
      Thread t2 = new Thread(() -> unsafeBus.bookSeatUnsafe("Bob"));
      Thread t3 = new Thread(() -> unsafeBus.bookSeatUnsafe("Charlie"));
      t1.start();
      t2.start();
      t3.start();
      t1.join();
      t2.join();
      t3.join();
      
      System.out.println("\n---With Synchronization---");
      BusReservation safeBus = new BusReservation();
      Thread t4 = new Thread(() -> safeBus.bookSeatSafe("Alice"));
      Thread t5 = new Thread(() -> safeBus.bookSeatSafe("Bob"));
      Thread t6 = new Thread(() -> safeBus.bookSeatSafe("Charlie"));
      t4.start();
      t5.start();
      t6.start();
      t4.join();
      t5.join();
      t6.join();
   }
}
```

### Output

![Program 9: Bus Reservation System (Multithreading) Output](BusReservationSystem/BusReservation%20Output.png)

---

## Program 10: Online Examination Result System (Enums & Autoboxing)

### Question

Develop a Java program to simulate an Online Examination Result System using Enumerations and Autoboxing. Create an enumeration `Result` with values `PASS`, `FAIL`, and `ABSENT`. Create a class `Student` with members `USN`, `Name`, `Marks`, and `Result Status`. Accept the marks from the user and determine the result status based on the following criteria: `Marks >= 40` - `PASS`, `Marks < 40` - `FAIL`, and `Marks = -1` - `ABSENT`. Store marks using wrapper objects and demonstrate autoboxing and unboxing while calculating and displaying the result.

### Java Code

**File:** [`ExamResultSystem/ExamResultSystem.java`](ExamResultSystem/ExamResultSystem.java)

```java
import java.util.Scanner;

// 1. Enumeration for Result Status
enum Result {
PASS,
FAIL,
ABSENT
}

// 2. Student Class
class Student {
private String usn;
private String name;
private Integer marks; // Wrapper class used instead of primitive int
private Result resultStatus;

// Constructor
public Student(String usn, String name, int rawMarks) {
this.usn = usn;
this.name = name;

// AUTOBOXING: Primitive 'int' is automatically converted into an 'Integer' object
this.marks = rawMarks;

this.resultStatus = evaluateResult();
}

// Method to determine result status
private Result evaluateResult() {
// UNBOXING: 'Integer' object (this.marks) is automatically converted back
// to primitive 'int' to perform relational comparisons (==, >=, <)
if (this.marks == -1) {
return Result.ABSENT;
} else if (this.marks >= 40) {
return Result.PASS;
} else {
return Result.FAIL;
}
}

// Method to display student details and result
public void displayResult() {
System.out.println("\n--- Examination Result ---");
System.out.println("USN : " + usn);
System.out.println("Name : " + name);

// UNBOXING: 'this.marks' is unboxed to check if the student was absent
if (this.marks == -1) {
System.out.println("Marks : N/A (Absent)");
} else {
System.out.println("Marks : " + marks);
}

System.out.println("Result Status : " + resultStatus);
}
}

// 3. Main Class
public class ExamResultSystem {
public static void main(String[] args) {

System.out.println("Name : Dharya Goyal\nUSN : 1BM25CS112\n");
Scanner scanner = new Scanner(System.in);

System.out.print("Enter Student USN: ");
String usn = scanner.nextLine();

System.out.print("Enter Student Name: ");
String name = scanner.nextLine();

System.out.print("Enter Marks (0-100, or -1 if Absent): ");
int inputMarks = scanner.nextInt();

// Create Student object (triggers autoboxing inside the constructor)
Student student = new Student(usn, name, inputMarks);

// Display final result
student.displayResult();

scanner.close();
}
}
```

### Output

![Program 10: Online Examination Result System (Enums & Autoboxing) Output](ExamResultSystem/ExamResultSystem%20Output.png)

---

## Program 11: Hospital Patient Record System (Generics)

### Question

Develop a Java program to simulate a Hospital Patient Record System using Generics. Create a generic class `Patient Record<T1, T2>` where `T1` represents the Patient ID and `T2` represents the Doctor Assigned. Include methods `addRecord(T1 patientID, T2 doctorAssigned)` to store patient details and `displayRecord()` to display the stored records. In the main method, use `BufferedReader` to accept input from the user. Demonstrate the generic class by creating a `PatientRecord<String, String>` object to store an alphanumeric Patient ID and Doctor Name, and a `PatientRecord<String, String>` object to store a numeric Patient ID entered as a string and Doctor Name. Store the entered details using the generic methods and display all patient records.

### Java Code

**File:** [`HospitalPatientSystem/HospitalPatientSystem.java`](HospitalPatientSystem/HospitalPatientSystem.java)

```java
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class PatientRecord<T1, T2> {
private T1 patientID;
private T2 doctorAssigned;

public void addRecord(T1 patientID, T2 doctorAssigned) {
this.patientID = patientID;
this.doctorAssigned = doctorAssigned;
}

public void displayRecord() {
System.out.println("Patient ID : " + patientID);
System.out.println("Doctor Assigned : " + doctorAssigned);
System.out.println("-----------------------------------");
}
}

public class HospitalPatientSystem {
public static void main(String[] args) throws IOException {
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

System.out.println("Name : Dharya Goyal\nUSN : 1BM25CS112\n");

// 1. Object for Alphanumeric Patient ID and Doctor Name
PatientRecord<String, String> record1 = new PatientRecord<>();
System.out.print("Enter Alphanumeric Patient ID: ");
String alphaId = br.readLine();
System.out.print("Enter Assigned Doctor Name: ");
String doc1 = br.readLine();
record1.addRecord(alphaId, doc1);

// 2. Object for Numeric Patient ID (entered as String) and Doctor Name
PatientRecord<String, String> record2 = new PatientRecord<>();
System.out.print("\nEnter Numeric Patient ID: ");
String numId = br.readLine();
System.out.print("Enter Assigned Doctor Name: ");
String doc2 = br.readLine();
record2.addRecord(numId, doc2);

// Display all stored patient records
System.out.println("\n--- Hospital Patient Records ---");
record1.displayRecord();
record2.displayRecord();
}
}
```

### Output

![Program 11: Hospital Patient Record System (Generics) Output](HospitalPatientSystem/HospitalPatientSystem%20Output.png)

---

## Program 12(a): Bus Route Management System (LinkedList)

### Question

a) Develop a Java program to simulate a Bus Route Management System using a `LinkedList`. Use the `LinkedList` collection to maintain the sequence of bus stops in a route. Implement operations to add new bus stops at the beginning, end, or a specified position in the route, remove a bus stop based on the stop name or position, search for a particular bus stop, and display the complete list of bus stops in the order of the route. Display appropriate messages for successful addition, deletion, or when a specified bus stop is not found.

### Java Code

**File:** [`BusRouteSystem/BusRouteSystem.java`](BusRouteSystem/BusRouteSystem.java)

```java
import java.util.LinkedList;
import java.util.Scanner;

public class BusRouteSystem {
    public static void main(String[] args) {

        System.out.println("Name : Dharya Goyal\nUSN : 1BM25CS112\n");
        LinkedList<String> route = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        // Pre-populating initial route stops
        route.add("Majestic");
        route.add("Basavanagudi");
        route.add("Jayanagar");

        System.out.println("--- Bus Route Management System ---");
        System.out.println("1. Add Stop at Beginning");
        System.out.println("2. Add Stop at End");
        System.out.println("3. Add Stop at Specific Position");
        System.out.println("4. Remove Stop by Name");
        System.out.println("5. Remove Stop by Position");
        System.out.println("6. Search for a Bus Stop");
        System.out.println("7. Display Complete Route");
        System.out.println("8. Exit");

        while (true) {
            System.out.print("\nEnter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    String firstStop = sc.nextLine();
                    route.addFirst(firstStop);
                    System.out.println("Added '" + firstStop + "' at the beginning of the route.");
                    break;

                case 2:
                    System.out.print("Enter stop name: ");
                    String lastStop = sc.nextLine();
                    route.addLast(lastStop);
                    System.out.println("Added '" + lastStop + "' at the end of the route.");
                    break;

                case 3:
                    System.out.print("Enter position (0 to " + route.size() + "): ");
                    int addPos = sc.nextInt();
                    sc.nextLine();
                    if (addPos >= 0 && addPos <= route.size()) {
                        System.out.print("Enter stop name: ");
                        String midStop = sc.nextLine();
                        route.add(addPos, midStop);
                        System.out.println("Added '" + midStop + "' at position " + addPos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 4:
                    System.out.print("Enter stop name to remove: ");
                    String remName = sc.nextLine();
                    if (route.remove(remName)) {
                        System.out.println("Removed '" + remName + "' from the route.");
                    } else {
                        System.out.println("Bus stop '" + remName + "' not found.");
                    }
                    break;

                case 5:
                    System.out.print("Enter position to remove (0 to " + (route.size() - 1) + "): ");
                    int remPos = sc.nextInt();
                    sc.nextLine();
                    if (remPos >= 0 && remPos < route.size()) {
                        String removed = route.remove(remPos);
                        System.out.println("Removed '" + removed + "' from position " + remPos + ".");
                    } else {
                        System.out.println("Invalid position.");
                    }
                    break;

                case 6:
                    System.out.print("Enter stop name to search: ");
                    String searchStop = sc.nextLine();
                    int index = route.indexOf(searchStop);
                    if (index != -1) {
                        System.out.println("Bus stop '" + searchStop + "' found at position " + index + ".");
                    } else {
                        System.out.println("Bus stop '" + searchStop + "' not found in the route.");
                    }
                    break;

                case 7:
                    if (route.isEmpty()) {
                        System.out.println("The route has no bus stops.");
                    } else {
                        System.out.println("Current Bus Route: " + String.join(" -> ", route));
                    }
                    break;

                case 8:
                    System.out.println("Exiting Bus Route Management System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
```

### Output

![Program 12(a): Bus Route Management System (LinkedList) Output](BusRouteSystem/BusRouteSystem%20Output.png)

---

## Program 12(b): College Placement Registration System (ArrayList & HashMap)

### Question

b) Develop a Java program to simulate a College Placement Registration System. Create a class `Student` with members `USN`, `Name`, `Branch`, and `CGPA`. Store all student records in an `ArrayList` and maintain a `HashMap` with `USN` as the key and the corresponding `Student` object as the value. Implement operations to register students, search by USN, remove records, and display all registered students using an `Iterator`.

### Java Code

**File:** [`PlacementRegistrationSystem/PlacementRegistrationSystem.java`](PlacementRegistrationSystem/PlacementRegistrationSystem.java)

```java
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Scanner;

class Student {
    String usn;
    String name;
    String branch;
    double cgpa;

    public Student(String usn, String name, String branch, double cgpa) {
        this.usn = usn;
        this.name = name;
        this.branch = branch;
        this.cgpa = cgpa;
    }

    @Override
    public String toString() {
        return "USN: " + usn + " | Name: " + name + " | Branch: " + branch + " | CGPA: " + cgpa;
    }
}

public class PlacementRegistrationSystem {
    public static void main(String[] args) {
        ArrayList<Student> studentList = new ArrayList<>();
        HashMap<String, Student> studentMap = new HashMap<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Name : Dharya Goyal\tUSN : 1BM25CS112");
        System.out.println("--- College Placement Registration System ---");
        System.out.println("1. Register Student");
        System.out.println("2. Search Student by USN");
        System.out.println("3. Remove Student Record");
        System.out.println("4. Display All Registered Students");
        System.out.println("5. Exit");

        while (true) {
            System.out.print("\nEnter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter USN: ");
                    String usn = sc.nextLine();

                    if (studentMap.containsKey(usn)) {
                        System.out.println("Student with USN " + usn + " is already registered.");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Branch: ");
                    String branch = sc.nextLine();
                    System.out.print("Enter CGPA: ");
                    double cgpa = sc.nextDouble();
                    sc.nextLine();

                    Student s = new Student(usn, name, branch, cgpa);
                    studentList.add(s);
                    studentMap.put(usn, s);
                    System.out.println("Student registered successfully.");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    String searchUsn = sc.nextLine();
                    Student found = studentMap.get(searchUsn);

                    if (found != null) {
                        System.out.println("Record Found -> " + found);
                    } else {
                        System.out.println("No student found with USN: " + searchUsn);
                    }
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    String removeUsn = sc.nextLine();
                    Student removed = studentMap.remove(removeUsn);

                    if (removed != null) {
                        studentList.remove(removed);
                        System.out.println("Record removed for USN: " + removeUsn);
                    } else {
                        System.out.println("No student found with USN: " + removeUsn);
                    }
                    break;

                case 4:
                    if (studentList.isEmpty()) {
                        System.out.println("No students registered yet.");
                    } else {
                        System.out.println("\n--- Registered Students ---");
                        Iterator<Student> itr = studentList.iterator();
                        while (itr.hasNext()) {
                            System.out.println(itr.next());
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting Placement Registration System.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
```

### Output

![Program 12(b): College Placement Registration System (ArrayList & HashMap) Output](PlacementRegistrationSystem/PlacementRegistrationSystem%20Output.png)

---
