package dao.jdbc.demo.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import dao.jdbc.demo.entity.Employee;
import dao.jdbc.demo.schema.EmployeeDao;
import dao.jdbc.demo.utils.DbUtils;

public class Ex02CreateTable {

	public static void main(String[] args){
		
		try {
			EmployeeDao dao = new EmployeeDaoImpl();
			int result = dao.createTable();
			if(result == 0) {
				System.out.println("Table is created successfully");
			}else {
				System.out.println("Failed to create a database");
			}
		} catch (SQLException e) {
			System.out.println("Oops ! Something went wrong");
			e.printStackTrace();
		}
	}

}
