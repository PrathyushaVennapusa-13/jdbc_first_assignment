package com.second;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class EmployeeDetails {

	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/second_jdbc_schema";
		String user="postgres";
		String pass="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			Connection c =DriverManager.getConnection(url,user,pass);
			Statement st = c.createStatement();
			String query ="CREATE TABLE employee(ID INT PRIMARY KEY ,NAME VARCHAR(20),SAL INT,EMAIL VARCHAR(50), GENDER CHAR(4))";
		 
			
			st.execute(query); 
			
			c.close();
			System.out.println("DATA INSERTED....");
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
