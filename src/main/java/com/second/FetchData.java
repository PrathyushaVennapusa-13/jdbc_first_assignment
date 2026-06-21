package com.second;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class FetchData {
	public static void main(String[] args) {
		String url="jdbc:postgresql://localhost:5432/second_jdbc_schema";
		String user="postgres";
		String pass="root";
		
		try {
			Class.forName("org.postgresql.Driver");
			
			Connection cn =DriverManager.getConnection(url,user,pass);
			Statement st = cn.createStatement();
			
			String query1 ="select * from employee where id=1";
			st.execute(query1); // step 4 execute
			ResultSet rs =  st.getResultSet();
			
			rs.next();
			System.out.print(rs.getInt(1)+" ");
			System.out.print(rs.getString(2)+" ");
			System.out.print(rs.getInt(3)+" ");
			System.out.print(rs.getString(4)+" ");
			System.out.println(rs.getString(5)+" ");
			System.out.println("FETCHED DATA BASED ON ID");
			System.out.println();
	
			
			
		

			String query2 ="select * from employee where email='Prathyusha@gmail.com'";
			st.execute(query2); // step 4 execute
			ResultSet rs1 =  st.getResultSet();
			
			rs1.next();
			System.out.print(rs1.getInt(1)+" ");
			System.out.print(rs1.getString(2)+" ");
			System.out.print(rs1.getInt(3)+" ");
			System.out.print(rs1.getString(4)+" ");
			System.out.println(rs1.getString(5)+" ");
			System.out.println("FETCHED DATA BASED ON EMAIL");
			System.out.println();
			
			
			
			
			String query3 ="select * from employee where gender='M'";
			st.execute(query3); // step 4 execute
			ResultSet rs3 =  st.getResultSet();
			
			while(rs3.next()) {
			System.out.print(rs3.getInt(1)+" ");
			System.out.print(rs3.getString(2)+" ");
			System.out.print(rs3.getInt(3)+" ");
			System.out.print(rs3.getString(4)+" ");
			System.out.println(rs3.getString(5)+" ");
			
			}
			System.out.println("FETCHED DATA BASED ON GENDER");
			System.out.println();

			String query4 ="select * from employee ";
			st.execute(query4); // step 4 execute
			ResultSet rs4 =  st.getResultSet();
			
			while(rs4.next()) {
			System.out.print(rs4.getInt(1)+" ");
			System.out.print(rs4.getString(2)+" ");
			System.out.print(rs4.getInt(3)+" ");
			System.out.print(rs4.getString(4)+" ");
			System.out.println(rs4.getString(5)+" ");
		
			}
			System.out.println("FETCHED ALL DATA BASED ");
			System.out.println();
			
				                               
		
			//step5: close the connection close belongs to the interface called Connection
			cn.close();
			System.out.println("Data fetched..");
		 } catch (Exception e) {
			e.printStackTrace();
		 }


	}

}
