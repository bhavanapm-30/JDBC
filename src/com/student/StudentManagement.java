package com.student;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;
public class StudentManagement {
	public static void main(String[] args) {
		java.util.Scanner sc=new Scanner(System.in);
		System.out.println("Enter student name: ");
		String name=sc.nextLine();
		System.out.println("Enter email: ");
		String email=sc.nextLine();
		System.out.println("Enter age: ");
		int age=sc.nextInt();
		System.out.println("Enter course: ");
		String course=sc.nextLine();
		course=sc.nextLine();
	
		String sql="INSERT INTO students"
				+"(name,email,age,course)"
				+"VALUES(?,?,?,?)";
		
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setString(1, name);
			ps.setString(2, email);
			ps.setInt(3, age);
			ps.setString(4,course);
			
			int result =ps.executeUpdate();
			if(result>0) {
				System.out.println("student Inserted Successfully!");
			}
					
				}catch(SQLException e) {
					e.printStackTrace();
				}
		sc.close();
	}

}
