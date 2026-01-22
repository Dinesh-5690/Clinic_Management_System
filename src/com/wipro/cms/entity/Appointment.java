package com.wipro.cms.entity;

public class Appointment {
	private String appointmentId;
	private String patientId;
	private String doctorId;
	private String appointmentDate;
	private String appointmentTime;
	private double consulationFee;
	
	public Appointment(String appointmentDate, String appointmentId, String appointmentTime, double consulationFee, String patientId, String doctorId) {
		this.appointmentDate=appointmentDate;
		this.appointmentId=appointmentId;
		this.appointmentTime= appointmentTime;
		this.consulationFee= consulationFee;
		this.patientId=patientId;
		this.doctorId=doctorId;
				
	}
	public String getAppointmentId() {
		return appointmentId;
	}
	
	public String getPatientId() {
		return patientId;
	}
	public String getDoctorId() {
		return doctorId;
	}
	public String getAppointmentDate() {
		return appointmentDate;
	}

	public String getAppointmentTime() {
		return appointmentTime;
	}
	
	public double getConsulationFee() {
		return consulationFee;
	}
	
}
