package com.second;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class UpdateData {

	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/second_jdbc_schema";
		String user="postgres";
		String pass="root";
		try {
			Class.forName("org.postgresql.Driver");
			Connection c =DriverManager.getConnection(url,user,pass);
			Statement st = c.createStatement();
			
			String query ="update employee set name= 'Mokshagna' where id=1";
			String query1="update employee set name ='PRATHIMA REDDY',email='prathimareddy@gamil.com', sal= 65000 where id=3";
            String query2= "update employee set sal=70000 where email='Prathyusha@gmail.com' ";
			
			st.execute(query); 
			st.execute(query1);
			st.execute(query2);
			c.close();
			System.out.println("DATA UPDATED....");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

}
