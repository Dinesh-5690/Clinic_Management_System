package com.wipro.cms.entity;

public class Patient {
private String patientid;
private String patientName;
private int age;
private String contactNumber;

public Patient(String patientid,int age,String contactNumber, String patientName) {
	this.patientid = patientid;
	this.contactNumber=contactNumber;
	this.age = age;
	this.patientName = patientName;
} 
 public int getage() {
	 return age;
 }
 
 public void setAge(int age) {
     this.age = age;
 }
 public String getpatientid() {
	 return patientid;
 }
 public void setPatientId(String patientId) {
     this.patientid = patientId;
 }
 public String getcontactName() {
	 return contactNumber;
 }
 public void setContactNumber(String contactNumber) {
     this.contactNumber = contactNumber;
 }
 
 public  String getpatientName() {
	 return patientName;
 }
 public void setPatientName(String patientName) {
     this.patientName = patientName;
 }


 
}

