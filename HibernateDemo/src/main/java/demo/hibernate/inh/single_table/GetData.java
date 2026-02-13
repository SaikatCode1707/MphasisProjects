package demo.hibernate.inh.single_table;

import java.util.List;

import org.hibernate.Session;

import demo.hibernate.utils.HbUtils;

public class GetData {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
		ContractualEmployee contractualEmployee = session.get(ContractualEmployee.class, 3);
		System.out.println(contractualEmployee);
		
		List<ContractualEmployee> employees = session.createQuery("from ContractualEmployee103",ContractualEmployee.class).getResultList();
		
		employees.forEach(emp->System.out.println(emp));
		
		session.close();
	}

}
