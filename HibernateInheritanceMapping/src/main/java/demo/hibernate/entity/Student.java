package demo.hibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_table")
@PrimaryKeyJoinColumn(name = "id")
public class Student extends User{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String course;
	private double fees_paid;
	
	public Student(int id, String name, String email,String course, double fees_paid) {
		super(id, name, email);
		this.course = course;
		this.fees_paid = fees_paid;
	}
	public Student() {
		super();
	}
	public Student(String name, String email, String course, double fees_paid) {
		super(name, email);
		this.course = course;
		this.fees_paid = fees_paid;
	}
	
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public double getFees_paid() {
		return fees_paid;
	}
	public void setFees_paid(double fees_paid) {
		this.fees_paid = fees_paid;
	}
	@Override
	public String toString() {
		return "Student [course=" + course + ", fees_paid=" + fees_paid + "]";
	}
	

}
