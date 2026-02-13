package demo.hibernate;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import demo.hibernate.entity.Address;
import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class Ex03InsertMultilpeData 
{
    public static void main( String[] args )
    {
    	Session session = HbUtils.getSessionFactory().openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	List<Employee> employees = new ArrayList<Employee>();
    	
    	employees.add(new Employee("Virat Kohli",new BigDecimal(25000),3000,Date.valueOf("2025-12-03"),false,3,'A', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("Sourav",new BigDecimal(20000),3000,Date.valueOf("2025-04-08"),false,3,'A', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("Ram",new BigDecimal(34000),3000,Date.valueOf("2022-03-03"),true,3,'D', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("sam",new BigDecimal(123000),3000,Date.valueOf("2021-12-03"),false,3,'C', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("jodu",new BigDecimal(2000),3000,Date.valueOf("2020-02-12"),true,3,'C', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("modu",new BigDecimal(56000),3000,Date.valueOf("2024-04-31"),true,3,'B', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("virat",new BigDecimal(45000),3000,Date.valueOf("2025-12-03"),false,3,'B', new Address("Pune","Maharastra","India")));
    	employees.add(new Employee("kohli",new BigDecimal(65000),3000,Date.valueOf("2025-12-03"),true,3,'B', new Address("Pune","Maharastra","India")));
    	
    	for(Employee employee : employees) {
    		session.persist(employee);
    	}
    	
    	transaction.commit();
    	session.close();
    	
    }
}
