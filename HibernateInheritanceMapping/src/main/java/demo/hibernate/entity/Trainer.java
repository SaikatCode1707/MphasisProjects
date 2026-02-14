package demo.hibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "trainer_table")
@PrimaryKeyJoinColumn(name = "id")
public class Trainer extends User{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String expertise;
	private double salary;
	public Trainer() {
		super();
	}
	public Trainer(int id, String name, String email, String expertise, double salary) {
		super(id, name, email);
		this.expertise = expertise;
		this.salary = salary;
	}
	public Trainer(String name, String email,String expertise, double salary) {
		super(name, email);
		this.expertise = expertise;
		this.salary = salary;
	}
	public String getExpertise() {
		return expertise;
	}
	public void setExpertise(String expertise) {
		this.expertise = expertise;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	@Override
	public String toString() {
		return "Trainer [expertise=" + expertise + ", salary=" + salary + "]";
	}
}
