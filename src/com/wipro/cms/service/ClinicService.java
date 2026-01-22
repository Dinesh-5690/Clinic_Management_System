package com.wipro.cms.service;

import java.util.ArrayList;
import java.util.UUID;
import com.wipro.cms.entity.Appointment;
import com.wipro.cms.entity.Doctor;
import com.wipro.cms.entity.Patient;
import com.wipro.cms.util.AppointmentException;
import com.wipro.cms.util.DoctorNotAvailableException;
import com.wipro.cms.util.InvalidPatientException;
public class ClinicService {
	private ArrayList<Patient>Patients ;
	private ArrayList<Doctor> Doctors;
	private ArrayList<Appointment> Appointments;
	public ClinicService(ArrayList<Patient> Patients, ArrayList<Doctor> Doctors, ArrayList<Appointment> Appointments  ) {
		
		this.Patients=Patients;
		this.Doctors=Doctors;
		this.Appointments=Appointments;	
	}
	public boolean validatePatient(String patientId) throws InvalidPatientException{
	for(Patient p:Patients) {
		if(p.getpatientid().equals(patientId))
		{
			return true;
		}
	} throw new InvalidPatientException();
		
	}
	   public boolean checkDoctorAvailability(String doctorId, String dateTime)
	            throws DoctorNotAvailableException {

	        for (Doctor d : Doctors) {
	            if (d.getDoctorId().equals(doctorId)) {
	                if (d.getBookedSlots().contains(dateTime)) {
	                    throw new DoctorNotAvailableException();
	                }
	                return true;
	            }
	        }
	        throw new DoctorNotAvailableException();
	    }

		
		
		

	public Appointment bookAppointment(String patientId, String doctorId, String date, String time) throws Exception {
		validatePatient(patientId);
			String dateTime = date + " "+ time;
		checkDoctorAvailability(doctorId,dateTime);
		String appointmentId = UUID.randomUUID().toString();
		double consulationFee = 450.00;
		Appointment appointment = new Appointment(date,appointmentId, time, consulationFee, patientId, doctorId);
		Appointments.add(appointment);
		for(Doctor d : Doctors) {
			 if (d.getDoctorId().equals(doctorId)) {
	                d.getBookedSlots().add(dateTime);
	                
	            }
	        }
		return appointment;
	}

	public void printAppointmentsByPatient(String patientId) {
		for(Appointment a: Appointments) {
			if(a.getPatientId().equals(patientId)) {
				System.out.println("AppointmentID: "+ a.getAppointmentId()+ " ,Doctor: "+a.getDoctorId() + ", Date: "+a.getAppointmentDate()+ ", Time: "+ a.getAppointmentTime()+ ", Consultation Fee: "+a.getConsulationFee());
			}
		}
	}

	public void cancelAppointment(String appointmentId) throws AppointmentException {

        Appointment found = null;

        for (Appointment a : Appointments) {
            if (a.getAppointmentId().equals(appointmentId)) {
                found = a;
                break;
            }
        }

        if (found == null) {
            throw new AppointmentException();
        }

        String dateTime = found.getAppointmentDate() + " " + found.getAppointmentTime();

        for (Doctor d : Doctors) {
            if (d.getDoctorId().equals(found.getDoctorId())) {
                d.getBookedSlots().remove(dateTime);
            }
        }

        Appointments.remove(found);
    }
}
