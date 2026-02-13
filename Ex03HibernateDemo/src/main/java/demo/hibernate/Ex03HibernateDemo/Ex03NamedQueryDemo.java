package demo.hibernate.Ex03HibernateDemo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class Ex03NamedQueryDemo {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
		System.out.println("------------1------------");
		Query<Employee> query1 = session.createNamedQuery("Employee.findAll",Employee.class);
		List<Employee> empList1 = query1.getResultList();
		System.out.println(empList1);
		
		
		System.out.println("------------2-------------");
		Query<Employee> query2 = session.createNamedQuery("Employee.findBySalary",Employee.class);
		query2.setParameter("sal", 50000);
		List<Employee> empList2 = query2.getResultList();
		System.out.println(empList2);
	}

}
