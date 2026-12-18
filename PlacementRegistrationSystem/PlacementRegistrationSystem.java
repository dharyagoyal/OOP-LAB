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
