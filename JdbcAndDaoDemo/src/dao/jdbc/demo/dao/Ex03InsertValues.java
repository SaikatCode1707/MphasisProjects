package dao.jdbc.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;

import dao.jdbc.demo.entity.Employee;
import dao.jdbc.demo.schema.EmployeeDao;
import dao.jdbc.demo.utils.DbUtils;

public class Ex03InsertValues {

	public static void main(String[] args){
		EmployeeDao dao = new EmployeeDaoImpl();
		Employee employee = new Employee("Saikat",99.99 , java.sql.Date.valueOf("2021-03-04") , "Biology");
		
		
		try {
			int result = dao.insertEmployee(employee);
			if(result == 1) {
				System.out.println("Value inserted successfully");
			}else {
				System.out.println("Failed to insert value in database");
			}
		} catch (SQLException e) {
			System.out.println("Oops ! Something went wrong");
			e.printStackTrace();
		}
	}

}
