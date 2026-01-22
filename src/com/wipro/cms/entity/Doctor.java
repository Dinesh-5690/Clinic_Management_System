package com.wipro.cms.entity;

import java.util.ArrayList;

public class Doctor {
  
    private String doctorId;          
    private String doctorName;        
    private String specialization;   
    private ArrayList<String> bookedSlots;

    public Doctor(String doctorId, String doctorName, String specialization) {
        this.doctorId = doctorId;
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.bookedSlots = new ArrayList<>(); 
    }

  
    public String getDoctorId() {
        return doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public String getSpecialization() {
        return specialization;
    }

    public ArrayList<String> getBookedSlots() {
        return bookedSlots;
    }


 




	
}
