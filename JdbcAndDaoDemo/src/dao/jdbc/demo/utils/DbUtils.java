package dao.jdbc.demo.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtils {
	public static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	public static final String URL = "jdbc:mysql://localhost:3306/";
	public static final String SCHEMA_URL = "jdbc:mysql://localhost:3306/company";
	public static final String USERNAME = "root";
	public static final String PASSWORD = "root@39";
	
	
	public static final String CREATE_SCHEMA = "create schema company";
	public static final String CREATE_TABLE = "create table employees(\r\n"
			+ "	id int auto_increment primary key,\r\n"
			+ "    `name` varchar(50) not null,\r\n"
			+ "    percentage decimal(5,2) null,\r\n"
			+ "    dateOfExam date null,\r\n"
			+ "    main_subject varchar(20) null\r\n"
			+ ")";	
	public static final String INSERT_TABLE = "insert into employees(`name`, `percentage`, `dateOfExam`,`main_subject`)\r\n"
			+ "values(?,?,?,?)";
	
	static {
		try {
			Class.forName(DRIVER);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public static Connection getConnection() throws SQLException {
		Connection connection = DriverManager.getConnection(URL,USERNAME,PASSWORD);
		System.out.println("\nConnected");
		return connection;
	}
	public static Connection getSchemaConnection() throws SQLException {
		Connection connection = DriverManager.getConnection(SCHEMA_URL,USERNAME,PASSWORD);
		System.out.println("\nConnected");
		return connection;
	}
}
