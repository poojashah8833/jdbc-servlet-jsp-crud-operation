package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.controller;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class DeleteStudentByIdController {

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
		   String deleteStudentByIdQuery =  "delete from student where id = 106";
		   
		   int row = statement.executeUpdate(deleteStudentByIdQuery);
		   
		   if(row!=0)
		   {
			   System.out.println("Data Deleted Sucessfully");
		   }
		   else {
			   System.out.println("No recod found or check with your id");
		   }
		    
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();		}
			
		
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

