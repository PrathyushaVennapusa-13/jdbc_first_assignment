package com.second;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DeleteData {

	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/second_jdbc_schema";
		String user="postgres";
		String pass="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection c =DriverManager.getConnection(url,user,pass);
			Statement st = c.createStatement();
			String query ="DELETE FROM EMPLOYEE WHERE GENDER='F'";
		 
			
			st.execute(query); 
			
			c.close();
			System.out.println("DATA DELETED....");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
