package dao.jdbc.demo.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import dao.jdbc.demo.entity.Employee;
import dao.jdbc.demo.schema.EmployeeDao;
import dao.jdbc.demo.utils.DbUtils;

public class EmployeeDaoImpl implements EmployeeDao{

	@Override
	public int createSchema()throws SQLException {
		int result = 0;
		try(Connection connection = DbUtils.getConnection();
			Statement stmt = connection.createStatement();
			){
			result = stmt.executeUpdate(DbUtils.CREATE_SCHEMA);
		}
		return result;
	}

	@Override
	public int createTable()throws SQLException {
		int result = 0;
		try(Connection connection = DbUtils.getSchemaConnection();
			Statement stmt = connection.createStatement();
			){
			
			result = stmt.executeUpdate(DbUtils.CREATE_TABLE);
		}
		return result;
	}

	@Override
	public int insertEmployee(Employee employee) throws SQLException {
		int result = 0;
		try(Connection connection = DbUtils.getSchemaConnection();
			PreparedStatement pStmt = connection.prepareStatement(DbUtils.INSERT_TABLE);	
			){
			pStmt.setString(1, employee.getName());
			pStmt.setDouble(2, employee.getPercentage());
			pStmt.setDate(3, employee.getDateOfExam());
			pStmt.setString(4, employee.getMain_subject());
			
			result = pStmt.executeUpdate();
		}
		return result;
	}
	
}
