package demo.jsp;

import java.time.LocalDate;
import java.util.Arrays;

public class Student {
	private String name;
	private long mobileNumber;
	private LocalDate dateOfAdmissionDate;
	private String[] subjects;
	public Student(String name, long mobileNumber, LocalDate dateOfAdmissionDate, String[] subjects) {
		super();
		this.name = name;
		this.mobileNumber = mobileNumber;
		this.dateOfAdmissionDate = dateOfAdmissionDate;
		this.subjects = subjects;
	}
	
	
	public String getName() {
		return name;
	}


	public long getMobileNumber() {
		return mobileNumber;
	}


	public LocalDate getDateOfAdmissionDate() {
		return dateOfAdmissionDate;
	}


	public String[] getSubjects() {
		return subjects;
	}


	@Override
	public String toString() {
		return "Student [name=" + name + ", mobileNumber=" + mobileNumber + ", dateOfAdmissionDate="
				+ dateOfAdmissionDate + ", subjects=" + Arrays.toString(subjects) + "]";
	}
}
