package com.wipro.cms.main;
import java.util.ArrayList;

import com.wipro.cms.entity.Patient;
import com.wipro.cms.entity.Doctor;
import com.wipro.cms.entity.Appointment;

import com.wipro.cms.service.ClinicService;

import com.wipro.cms.util.InvalidPatientException;
import com.wipro.cms.util.DoctorNotAvailableException;
import com.wipro.cms.util.AppointmentException;

public class Main {

    public static void main(String[] args) {
        ArrayList<Patient> patients = new ArrayList<>();
        patients.add(new Patient("P001",35,"9876543210", "Rohit Mehra"));
        patients.add(new Patient("P002", 28, "9123456780", "Anjali Rao"));
        ArrayList<Doctor> doctors = new ArrayList<>();
        doctors.add(new Doctor("D101", "Dr. Arvind Kumar", "Dermatology"));
        doctors.add(new Doctor("D102", "Dr. Meera Singhal", "Pediatrics"));  
        ArrayList<Appointment> appointments = new ArrayList<>();
        ClinicService service = new ClinicService(patients, doctors, appointments);
        try {
            Appointment a = service.bookAppointment(
                    "P001",
                    "D101",
                    "2025-01-12",
                    "10:00 AM"
            );

            System.out.println("Appointment Booked Successfully!");
            System.out.println("Appointment ID: " + a.getAppointmentId());
            System.out.println("\n--- Patient Appointment History ---");
            service.printAppointmentsByPatient("P001");
            System.out.println("\nNow cancelling appointment...");
            service.cancelAppointment(a.getAppointmentId());
            System.out.println("Appointment Cancelled Successfully!");
            System.out.println("\n--- Patient Appointment History After Cancellation ---");
            service.printAppointmentsByPatient("P001");
        } catch (InvalidPatientException ipe) {
            System.out.println(ipe.toString());
        } catch (DoctorNotAvailableException dna) {
            System.out.println(dna.toString());
        } catch (AppointmentException ae) {
            System.out.println(ae.toString());
        } catch (Exception ex) {
            System.out.println("Unexpected Error: " + ex.toString());
        }
    }
}
