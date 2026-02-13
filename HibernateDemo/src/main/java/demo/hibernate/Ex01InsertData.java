package demo.hibernate;

import java.math.BigDecimal;
import java.sql.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import demo.hibernate.entity.Address;
import demo.hibernate.entity.Employee;
import demo.hibernate.utils.HbUtils;

public class Ex01InsertData 
{
    public static void main( String[] args )
    {
    	Session session = HbUtils.getSessionFactory().openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	Address address = new Address("Pune","Maharastra","India");
//    	Employee103 employee = new Employee103("Saikat",new BigDecimal(25000),3000,Date.valueOf("2025-12-03"),false,3,'A', address);
    	Employee employee = new Employee();
    	employee.setName("Shyam");
    	employee.setActive(false);
    	employee.setExperience(3);
    	employee.setGrade('C');
    	employee.setBonus(4000);
    	employee.setJoiningDate(Date.valueOf("2021-03-03"));
    	employee.setSalary(new BigDecimal(20000));
    	employee.setAddress(address);
    	
    	
    	session.persist(employee);
    	
    	transaction.commit();
    	session.close();
    	
    }
}
