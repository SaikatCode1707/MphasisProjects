package demo.hibernate;

import org.hibernate.Session;

import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class Ex02GetOneEmployee {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
		Employee employee = session.load(Employee.class, 2);
		if(employee != null){
			System.out.println(employee);
		}else {
			System.out.println("Employee103 not found");
		}
		session.close();

	}

}
