package demo.hibernate.one_to_one;

import org.hibernate.Session;
import org.hibernate.Transaction;

import demo.hibernate.utils.HbUtils;

public class CrudDemo {

	public static void main(String[] args) {
		//update 
		Session session = HbUtils.getSessionFactory().openSession();
		Transaction transaction = session.beginTransaction();
		
		//get the data 
//		Employee employee = session.get(Employee.class, 2);
//		System.out.println(employee);
		//update the data 
//		employee.setLaptop(new Laptop("Macbook Air M2","ydgyd7"));
//		
//		session.remove(employee);
		
		//get laptop id = 1;
//		Laptop laptop = session.get(Laptop.class, 1);
//		System.out.println(laptop);
		
		// remove the laptop with id = 1;
//		session.remove(laptop);
		
		Employee employee = session.get(Employee.class, 1);
		System.out.println(employee);
		
		session.remove(employee);
		
		transaction.commit();
		session.close();
		
	}

}
