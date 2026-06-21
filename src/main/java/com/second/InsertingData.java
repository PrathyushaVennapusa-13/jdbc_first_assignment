package com.second;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertingData {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/second_jdbc_schema";
		String user="postgres";
		String pass="root";
		try {
			Class.forName("org.postgresql.Driver");
			Connection c =DriverManager.getConnection(url,user,pass);
			Statement st = c.createStatement();
		     String query="INSERT INTO EMPLOYEE VALUES(1,'MOKSHA',50000,'Moksha@gmail.com','M'),(2,'NIKHIL',60000,'Nikhil@gmail.com','M'),(3,'PRATHIMA',100000,'Prathima@gmail.com','F')";
			String query1="INSERT INTO EMPLOYEE VALUES(4,'SUJATHA',50000,'Sujatha@gmail.com','F'),(5,'CHANDRA',70000,'Chandra@gmail.com','M'),(6,'PRATHYUSHA',150000,'Prathyusha@gmail.com','F'),(7,'RENUKA',120000,'Renuka@gmail.com','F')";
			
			st.execute(query); 
			st.execute(query1);
			c.close();
			System.out.println("DATA INSERTED....");
		} catch (Exception e) {
			e.printStackTrace();
		}


	}

}
