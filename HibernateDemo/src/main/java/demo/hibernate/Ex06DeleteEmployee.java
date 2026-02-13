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

public class Ex06DeleteEmployee 
{
    public static void main( String[] args )
    {
    	Session session = HbUtils.getSessionFactory().openSession();
    	
    	Transaction transaction = session.beginTransaction();
    	Employee employee = session.get(Employee.class, 1);
    	session.remove(employee);
    	
    	
    	transaction.commit();
    	session.close();
    	
    }
}
