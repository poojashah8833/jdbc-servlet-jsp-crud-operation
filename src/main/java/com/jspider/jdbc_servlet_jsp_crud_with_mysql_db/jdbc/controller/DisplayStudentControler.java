package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;


public class DisplayStudentControler {
	public static void main(String[] args) {
		Connection connection=null;
		Statement statement=null;
		
		try {
			  //step-1 load and register driver
			Driver driver =new Driver();
			DriverManager.registerDriver(driver);
						
			
			//Step-2 create statement
			String url = "jdbc:mysql://localhost:3306/jdbc-m17";
			String username = "root";
			String password = "root";
			
		    connection	= DriverManager.getConnection(url, username, password);
		    
		    
		    		
			//step-3 create statement to send sql query to db
		    statement  = connection.createStatement();
		    
		    //step-4 execute query
		   String displayStudentQuery =  "Select * from student where id = 6786";
		   
		   ResultSet resultSet = statement.executeQuery(displayStudentQuery);
		   
		   if(resultSet.next())
		   {
			   int id = resultSet.getInt("id");
			   String name = resultSet.getString("name");
			   String email = resultSet.getString("email");
			   long phone = resultSet.getLong("phone");
			   String pass = resultSet.getString("password");
			   Date dob = resultSet.getDate("dob");
			   		   
			   
			   System.out.println("id = "+id);
			   System.out.println("name = "+name);
			   System.out.println("email = "+email);
			   System.out.println("phone = "+phone);
			   System.out.println("password = "+pass);
			   System.out.println("DOB = "+dob);

			   System.out.println("==========================");

		   }
		   else {
			   System.out.println("Given id is not found");
		   }
		    
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
		
		finally {
			
			
				//step-4 close resources
				if(statement!=null) {

				try {
					statement.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}	
				}
				if(connection!=null)
				{
					try {
						connection.close();
					} catch (SQLException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}							
		}
			
	}
	
}




			
		
	

		
	
	



