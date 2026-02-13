package demo.hibernate.inh.single_table;

import java.math.BigDecimal;
import java.sql.Date;

import org.hibernate.Session;
import org.hibernate.Transaction;

import demo.hibernate.entity.Address;
import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class SingleTableDemo {

	public static void main(String[] args) {
		Employee101 e1 = new Employee101("Yashika");
		RegularEmployee regularEmployee1 = new RegularEmployee("Gautami",37820,10230);
		ContractualEmployee contractualEmployee1 = new ContractualEmployee("Ketanpal",5000,"2 months");
		
		
		Session session = HbUtils.getSessionFactory().openSession();
    	Transaction transaction = session.beginTransaction();
    	
    	
    	session.persist(e1);
    	session.persist(regularEmployee1);
    	session.persist(contractualEmployee1);
    	
    	transaction.commit();
    	session.close();
	}

}
