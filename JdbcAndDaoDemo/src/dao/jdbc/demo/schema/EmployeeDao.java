package dao.jdbc.demo.schema;

import java.sql.SQLException;

import dao.jdbc.demo.entity.Employee;

public interface EmployeeDao {
	
	int createSchema() throws SQLException;
	
	int createTable() throws SQLException;
	
	int insertEmployee(Employee employee) throws SQLException;
}
