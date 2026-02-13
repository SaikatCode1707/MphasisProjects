package demo.hibernate.inh.sub_class;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;


public class GetData {

	public static void main(String[] args) {
		Session session = new Configuration()
				.configure("demo/hibernate/inh/joined_table/cfg.xml")
				.buildSessionFactory()
				.openSession();
		
		ContractualEmployee103 contractualEmployee103 = session.get(ContractualEmployee103.class, 3);
		System.out.println(contractualEmployee103);
		
		List<ContractualEmployee103> employees = session.createQuery("from ContractualEmployee103",ContractualEmployee103.class).getResultList();
		
		employees.forEach(emp->System.out.println(emp));
		
		session.close();
	}

}
