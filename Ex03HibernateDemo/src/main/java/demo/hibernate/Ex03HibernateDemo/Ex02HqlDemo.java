package demo.hibernate.Ex03HibernateDemo;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class Ex02HqlDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Session session = HbUtils.getSessionFactory().openSession();
		
		System.out.println("------------1----------------");
		String hql1 = "from Employee";
		Query<Employee> query1 = session.createQuery(hql1,Employee.class);
		List<Employee> empList1 = query1.getResultList();
		
		System.out.println(empList1);
		
		
		
		System.out.println("------------2----------------");
		String hql2 = "from Employee e where e.salary > 50000";
		Query<Employee> query2 = session.createQuery(hql2,Employee.class);
		List<Employee> empList2 = query2.getResultList();
		
		System.out.println(empList2);
		

		System.out.println("------------3----------------");
		String hql3 = "from Employee e where e.salary > :sal and e.grade = :g";
		Query<Employee> query3 = session.createQuery(hql3,Employee.class);
		query3.setParameter("sal", new BigDecimal(31000));
		query3.setParameter("g", 'C');
		List<Employee> empList3 = query3.getResultList();
		
		System.out.println(empList3);
		
		System.out.println("------------4----------------");
		String hql4 = "select e.name from Employee e";
		Query<String> query4 = session.createQuery(hql4,String.class);
		List<String> empList4 = query4.getResultList();
		
		System.out.println(empList4);
		
		System.out.println("------------5----------------");
		String hql5 = "select e.name,e.salary from Employee e";
		Query<Object[]> query5 = session.createQuery(hql5,Object[].class);
		List<Object[]> empList5 = query5.getResultList();
		
		empList5.forEach(obj -> System.out.println((String)obj[0]+" : "+(BigDecimal)obj[1]));
		
		
		System.out.println("------------6----------------");
		String hql6 = "select count(e) from Employee e";
		Query<Long> query6 = session.createQuery(hql6,Long.class);
		Long numberOfEmployee = query6.getSingleResult();
		
		System.out.println(numberOfEmployee);
	
		
		System.out.println("------------7----------------");
		String hql7 = "select avg(e.salary) from Employee e";
		Query<Double> query7 = session.createQuery(hql7,Double.class);
		Double avgSalary = query7.getSingleResult();
		
		System.out.println(avgSalary);
		
		session.beginTransaction();
		
		System.out.println("------------8----------------");
		String hql8 = "update Employee e set e.bonus = :b where e.id = :id";
		MutationQuery query8 = session.createMutationQuery(hql8);
		query8.setParameter("b", 5000.0);
		query8.setParameter("id", 2);
		
		int numberOfRowsUpdated = query8.executeUpdate();
		
		System.out.println(numberOfRowsUpdated);
		
		
		
		System.out.println("------------9----------------");
		String hql9 = "delete Employee e where e.salary <= :sal";
		MutationQuery query9 = session.createMutationQuery(hql9);
		query9.setParameter("sal", 20000.0);
		
		int numberOfRowsDeleted = query9.executeUpdate();
		
		System.out.println(numberOfRowsDeleted);
		
		
		
		session.getTransaction().commit();
		session.close();
		
		
	}

}
