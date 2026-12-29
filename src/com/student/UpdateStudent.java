package com.student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
public class UpdateStudent {
	public static void main(String[] args) {
		String sql=
				"UPDATE students SET course=? WHERE id=?";
		try(Connection con=DBConnection.getConnection();
				PreparedStatement ps=con.prepareStatement(sql)){
			ps.setString(1,"spring boot");
			ps.setInt(2, 2);
			
			int result=ps.executeUpdate();
			
			if(result>0) {
				System.out.println("student update successfully");
			}else {
				System.out.println("student not found");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
