package demo.hibernate.inh.sub_class;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name="103employee")
@Inheritance(strategy = InheritanceType.TABLE_PER_CLASS)
public class Employee103 {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id;
	
	@Column(length = 50)
	private String name;
	public Employee103(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	public Employee103(String name) {
		super();
		this.name = name;
	}
	public Employee103() {
		super();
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
	@Override
	public String toString() {
		return "Employee103 [id=" + id + ", name=" + name + "]";
	}
	
}
