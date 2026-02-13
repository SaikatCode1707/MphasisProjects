package demo.spring.core.life_cycle;

public class Course {
	private String title;
	private double fees;
	public Course() {
		super();
		System.out.println("Default constructor of Course");
	}
	public Course(String title, double fees) {
		super();
		this.title = title;
		this.fees = fees;
		System.out.println("Parametrize constructor of course");
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
		System.out.println("setTitle() of course");
	}
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
		System.out.println("setFees() of course");
	}
	@Override
	public String toString() {
		return "Course [title=" + title + ", fees=" + fees + "]";
	}
	
	public void abc() {
		System.out.println("Destroy method of Course");
	}
	public void des() {
		System.out.println("Destroy method of course");
	}
	
}
