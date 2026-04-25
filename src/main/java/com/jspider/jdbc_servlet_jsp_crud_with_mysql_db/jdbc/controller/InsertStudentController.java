package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class InsertStudentController {
	public static void main(String[] args)  {		
		Connection connection=null;
		Statement statement=null;
		try {
			//step-1 load/register driver software
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			//step-2 create connection
			String url = "jdbc:mysql://localhost:3306/jdbc-m17";
			String username = "root";
			String password = "root";
			 connection = DriverManager.getConnection(url, username, password);
			
			System.out.println(connection);
			
			//step-3 create statement to send SQl to DB
			statement = connection.createStatement();
			
			String insertStudentQuery = "insert into student(id,name,email,phone,password,dob) values(6787,'rahul','rahu76@gmail.com',565763456,'rahul@13','2002-12-02')";
			
			//step-4 execute query
			int a = statement.executeUpdate(insertStudentQuery);
			
			if(a!=0)
			{
				System.out.println("data inserted");
			}
			else {
				System.out.println("something went wrong");
			}
			
			
			
		}
		catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();

		}
		
		finally {
			
				try {
					//step-4 close resources
					if(statement!=null) {

					statement.close();	
					}
					if(connection!=null)
					{
						connection.close();
					}
				} 
				
				catch (SQLException e) {
					e.printStackTrace();
				}
				
			}
		}		
		
}






