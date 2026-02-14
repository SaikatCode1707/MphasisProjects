package demo.hibernate.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;

@Entity
@Table(name = "admin_table")
@PrimaryKeyJoinColumn(name = "id")
public class Admin extends User{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String department;
	private String access_level;
	
	
	public Admin() {
		super();
	}
	

	public Admin(int id, String name, String email, String department, String access_level) {
		super(id, name, email);
		this.department = department;
		this.access_level = access_level;
	}
	

	public Admin(String name, String email, String department, String access_level) {
		super(name, email);
		this.department = department;
		this.access_level = access_level;
	}
	

	public String getDepartment() {
		return department;
	}


	public void setDepartment(String department) {
		this.department = department;
	}


	public String getAccess_level() {
		return access_level;
	}


	public void setAccess_level(String access_level) {
		this.access_level = access_level;
	}


	@Override
	public String toString() {
		return "Admin [department=" + department + ", access_level=" + access_level + "]";
	}
}
