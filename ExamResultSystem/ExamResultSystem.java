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