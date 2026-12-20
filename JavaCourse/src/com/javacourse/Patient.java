package com.javacourse;

public class Patient {
	int patientId;
    String patientName;
    int age;
    String doctorName;
    String appointmentDate;

    // Parameterized constructor
    Patient(int patientId, String patientName, int age, String doctorName, String appointmentDate) {
        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.doctorName = doctorName;
        this.appointmentDate = appointmentDate;
    }

    // Copy constructor
    Patient(Patient other) {
        this.patientId = other.patientId;
        this.patientName = other.patientName;
        this.age = other.age;
        this.doctorName = other.doctorName;
        this.appointmentDate = other.appointmentDate;
    }

    // Method to display patient information
    void displayPatientInfo() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Age: " + age);
        System.out.println("Doctor Name: " + doctorName);
        System.out.println("Appointment Date: " + appointmentDate);
    }

    public static void main(String[] args) {
        // Original patient object
        Patient original = new Patient(101, "Asefeh Bakhshian", 45, "Dr. Smith", "2026-12-15");

        // Copied patient object using the copy constructor
        Patient followUp = new Patient(original);

        // Change the copied patient's doctor name and appointment date
        followUp.doctorName = "Dr. Brown";
        followUp.appointmentDate = "2027-01-10";

        // Display both records
        System.out.println("--- Original Patient Record ---");
        original.displayPatientInfo();

        System.out.println("\n--- Follow-up Patient Record (Copy) ---");
        followUp.displayPatientInfo();
    }
}
