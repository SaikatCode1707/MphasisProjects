package demo.hibernate.inh.single_table;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue(value = "contractual-employee")
public class ContractualEmployee extends Employee101{
	
	private float hourlyRate;
	private String duration;
	public ContractualEmployee() {
		super();
	}
	public ContractualEmployee(int id, String name, float hourlyRate, String duration) {
		super(id, name);
		this.hourlyRate = hourlyRate;
		this.duration = duration;
	}
	public ContractualEmployee(String name, float hourlyRate, String duration) {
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
