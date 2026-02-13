package demo.hibernate.inh.joined_table;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


public class JoinedTableDemo {

	public static void main(String[] args) {
		Session session = new Configuration()
								.configure("demo/hibernate/inh/joined_table/cfg.xml")
								.buildSessionFactory()
								.openSession();
		Transaction transaction = session.beginTransaction();
		
		Employee102 e1 = new Employee102("Juhi");
		RegularEmployee102 regularEmployee1 = new RegularEmployee102("Veer",37820,10230);
		ContractualEmployee102 contractualEmployee1 = new ContractualEmployee102("Shrikant",5000,"2 months");
		
		
		session.persist(e1);
		session.persist(regularEmployee1);
		session.persist(contractualEmployee1);
		
		transaction.commit();
		session.close();
	}

}
