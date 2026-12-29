package com.student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class DeleteStudent {
	public static void main(String[] args) {
		String sql="DELETE FROM students WHERE id= ?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
	
			ps.setInt(1, 6);
			
			int result=ps.executeUpdate();
			
			if(result>0) {
				System.out.println("Student Deleted successfully");
			}else {
				System.out.println("Student not found");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}
}
