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

public class Ex05UpdateEmployee 
{
    public static void main( String[] args )
    {
    	Session session = HbUtils.getSessionFactory().openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	
    	Employee employeeToUpdate = session.get(Employee.class, 2);
    	employeeToUpdate.setName("Harshita Goyal");
    	employeeToUpdate.getAddress().setCity("Mumbai");
    	
    	
    	transaction.commit();
    	session.close();
    	
    }
}
