package com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.connection.jdbcConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.jspider.jdbc_servlet_jsp_crud_with_mysql_db.jdbc.connection.JdbcConnection;

public class InsertStudentByPreparedController {
	public static void main(String[] args ) {
		
		Connection connection = JdbcConnection.createConnection();
		
		PreparedStatement ps = null;
		
		String insertStudentQuery = "insert into student(id,name,email,phone,password,dob) values(?,?,?,?,?,?)";
		
		try {
			ps = connection.prepareStatement(insertStudentQuery);
			
			ps.setInt(1, 1231);
			ps.setString(2, "raju");
			ps.setString(3, "raju@gmail.com");
			ps.setLong(4, 8354343432L);
			ps.setString(5, "raju231");
			ps.setObject(6, "1999-02-25");
			
			int a = ps.executeUpdate();
			
			String msg  = a!=0?"inserted":"something went wrong";
			
			System.out.println(msg);
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		finally {
			if(ps!=null)
			{
				try {
					ps.close();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}
		
		
	}

}
