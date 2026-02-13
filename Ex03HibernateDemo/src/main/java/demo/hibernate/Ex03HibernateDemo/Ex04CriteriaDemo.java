package demo.hibernate.Ex03HibernateDemo;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public class Ex04CriteriaDemo {

	public static void main(String[] args) {
		Session session = HbUtils.getSessionFactory().openSession();
		
		CriteriaBuilder cb = session.getCriteriaBuilder();
		CriteriaQuery<Employee> cq = cb.createQuery(Employee.class);

		Root<Employee> root = cq.from(Employee.class);

		Predicate salaryCondition =
		        cb.gt(root.get("salary"), new BigDecimal("60000"));

		Predicate gradeCondition =
		        cb.equal(root.get("grade"), 'C');

		cq.select(root)
		 .where(cb.and(salaryCondition, gradeCondition));

		Query<Employee> query = session.createQuery(cq);
		List<Employee> list = query.getResultList();

		System.out.println(list);
		
		session.close();
	}

}
