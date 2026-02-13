package demo.spring.core.auto_java_cfg;

public class Certificate {
	private int id;
	private String title;
	private double fees;
	public Certificate() {
		super();
	}
	public Certificate(int id, String title, double fees) {
		super();
		this.id = id;
		this.title = title;
		this.fees = fees;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public double getFees() {
		return fees;
	}
	public void setFees(double fees) {
		this.fees = fees;
	}
	@Override
	public String toString() {
		return "Certificate [id=" + id + ", title=" + title + ", fees=" + fees + "]";
	}
	
}
