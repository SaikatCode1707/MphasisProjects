package demo.hibernate.inh.joined_table;
import jakarta.persistence.Entity;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "102contract_employee")
@PrimaryKeyJoinColumn(name = "id")
public class ContractualEmployee102 extends Employee102{
	
	private float hourlyRate;
	private String duration;
	public ContractualEmployee102() {
		super();
	}
	public ContractualEmployee102(int id, String name, float hourlyRate, String duration) {
		super(id, name);
		this.hourlyRate = hourlyRate;
		this.duration = duration;
	}
	public ContractualEmployee102(String name, float hourlyRate, String duration) {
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
