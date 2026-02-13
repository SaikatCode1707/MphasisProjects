package demo.hibernate;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class Ex04GetAllEmployee {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
		Query<Employee> empQuery = session.createQuery("from Employee103",Employee.class);
		
		List<Employee> empList = empQuery.getResultList();
		
		empList.forEach(emp->System.out.println(emp));
		session.close();

	}

}
