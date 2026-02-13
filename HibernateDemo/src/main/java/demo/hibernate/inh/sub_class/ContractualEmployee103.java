package demo.hibernate.inh.sub_class;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "103contract_employee")
public class ContractualEmployee103 extends Employee103{
	
	private float hourlyRate;
	private String duration;
	public ContractualEmployee103() {
		super();
	}
	public ContractualEmployee103(int id, String name, float hourlyRate, String duration) {
		super(id, name);
		this.hourlyRate = hourlyRate;
		this.duration = duration;
	}
	public ContractualEmployee103(String name, float hourlyRate, String duration) {
		super(name);
		this.hourlyRate = hourlyRate;
		this.duration = duration;
	}
	public float getHourlyRate() {
		return hourlyRate;
	}
	public void setHourlyRate(float hourlyRate) {
		this.hourlyRate = hourlyRate;
	}
	public String getDuration() {
		return duration;
	}
	public void setDuration(String duration) {
		this.duration = duration;
	}
	@Override
	public String toString() {
		return "ContractualEmployee103 [hourlyRate=" + hourlyRate + ", duration=" + duration + ", toString()="
				+ super.toString() + "]";
	}
}
