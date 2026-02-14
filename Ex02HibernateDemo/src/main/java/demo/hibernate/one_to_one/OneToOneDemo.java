package demo.hibernate.one_to_one;

import org.hibernate.Session;
import org.hibernate.Transaction;

import demo.hibernate.utils.HbUtils;

public class OneToOneDemo {

	public static void main(String[] args) {
		Session session =HbUtils.getSessionFactory().openSession();
		Transaction  transaction = session.beginTransaction();
		
		Laptop laptop = new Laptop("Macbook Air M3" , "dfuefuwhh9");
		Employee employee = new Employee("Sourav",laptop);
		
		session.persist(employee);
		
		transaction.commit();
		session.close();
	}

}
