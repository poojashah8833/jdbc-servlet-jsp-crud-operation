package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import com.mysql.cj.jdbc.Driver;

public class JdbcConnection {
	
	public static Connection createConnection()
	{
		try {
			//step-1 register driver
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			
			//step-2 create connection
			String url = "jdbc:mysql://localhost:3306/jdbc-m17";
			String username = "root";
			String password = "root";
			
			Connection connection = DriverManager.getConnection(url, username, password);
			
			return connection;

			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			return null;
		}
			
	}
	
}
