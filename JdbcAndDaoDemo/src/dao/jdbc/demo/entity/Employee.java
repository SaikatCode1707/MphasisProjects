package dao.jdbc.demo.entity;

import java.sql.Date;

public class Employee {
	private int id;
	private String name;
	private double percentage;
	private Date dateOfExam;
	private String main_subject;
	public Employee() {
		super();
	}
	
	public Employee(String name, double percentage, Date dateOfExam, String main_subject) {
		super();
		this.name = name;
		this.percentage = percentage;
		this.dateOfExam = dateOfExam;
		this.main_subject = main_subject;
	}

	public Employee(int id, String name, double percentage, Date dateOfExam,String main_subject) {
		super();
		this.id = id;
		this.name = name;
		this.percentage = percentage;
		this.dateOfExam = dateOfExam;
		this.main_subject = main_subject;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public Date getDateOfExam() {
		return dateOfExam;
	}

	public void setDateOfExam(Date dateOfExam) {
		this.dateOfExam = dateOfExam;
	}

	public String getMain_subject() {
		return main_subject;
	}

	public void setMain_subject(String main_subject) {
		this.main_subject = main_subject;
	}
	
	
	
}
