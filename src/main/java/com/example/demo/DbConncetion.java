package com.example.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class DbConncetion {
	
	public static void main(String[] args) {
		try {
			// JDBC db connection
			Connection con = DriverManager.getConnection(
					"jdbc:mysql://localhost:3306/college","root","Thangam@4699");
			System.out.println("Database conncected");
			
			// Create record
			String query = "Insert into student(name,department) values('Venkatesu ','IT')";
			Statement st=con.createStatement();
			st.executeUpdate(query);			
			System.out.println("Student added");
			
			// Read
			ResultSet rs=st.executeQuery("select * from student");
			while(rs.next()) {
				System.out.println(rs.getString("name"));
			}
			
			// Updation
			Statement st1=con.createStatement();
			st1.executeUpdate("update student set department='ECE' where id =7 ");
			System.out.println("Student record has been updated");
			
			// Deletion
			Statement st3 = con.createStatement();
			st3.executeUpdate("delete from student where id = 7");
			System.out.println("The student record has been deleted");
			
//			con.close();
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
