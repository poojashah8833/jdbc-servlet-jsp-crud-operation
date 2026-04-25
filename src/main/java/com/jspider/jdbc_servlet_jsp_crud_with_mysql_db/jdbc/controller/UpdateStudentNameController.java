package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.connection.JdbcConnection;

    public class UpdateStudentNameController {
	   public static void main(String[] args) {
		
		Connection connection = JdbcConnection.createConnection();
		Statement statement = null;
				
		try {
			statement = connection.createStatement();
			
			String updateStudentNameQuery = "update student set name ='rajesh', email='rahesh123@gmail.com',phone = '7653583562',password = 'rajesh123' where id = 7891";
			
			int a = statement.executeUpdate(updateStudentNameQuery);
			
			String msg = a!=0?"data updated":"something went wrong or check id";
			System.out.println(msg);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

}

