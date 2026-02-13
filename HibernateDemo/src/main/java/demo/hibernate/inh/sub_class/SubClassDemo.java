package demo.hibernate.inh.sub_class;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class SubClassDemo {

	public static void main(String[] args) {
		Session session = new Configuration()
								.configure("demo/hibernate/inh/sub_class/cfg.xml")
								.buildSessionFactory()
								.openSession();
		Transaction transaction = session.beginTransaction();
		
		Employee103 e1 = new Employee103("Rima");
		RegularEmployee103 regularEmployee1 = new RegularEmployee103("Hari",37820,10230);
		ContractualEmployee103 contractualEmployee1 = new ContractualEmployee103("Google",5000,"2 months");
		
		
		session.persist(e1);
		session.persist(regularEmployee1);
		session.persist(contractualEmployee1);
		
		transaction.commit();
		session.close();
	}

}
