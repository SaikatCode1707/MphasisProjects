package demo.hibernate.inh.joined_table;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;


public class GetData {

	public static void main(String[] args) {
		Session session = new Configuration()
				.configure("demo/hibernate/inh/joined_table/cfg.xml")
				.buildSessionFactory()
				.openSession();
		
		ContractualEmployee102 contractualEmployee102 = session.get(ContractualEmployee102.class, 3);
		System.out.println(contractualEmployee102);
		
		List<ContractualEmployee102> employees = session.createQuery("from ContractualEmployee103",ContractualEmployee102.class).getResultList();
		
		employees.forEach(emp->System.out.println(emp));
		
		session.close();
	}

}
