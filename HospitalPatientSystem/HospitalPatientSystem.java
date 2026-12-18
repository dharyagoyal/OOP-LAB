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