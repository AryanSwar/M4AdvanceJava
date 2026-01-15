package com;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ThirdUsingPrepared {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost:5432/first";
			String username = "postgres";
			String password = "root";
			
			Connection con = DriverManager.getConnection(url,username,password);
			
			
			PreparedStatement stmt = con.prepareStatement("insert into first values(?,?)");
			int x = 15;
			
			for(int i=1;i<=5;i++) {
				stmt.setInt(1,x++);
				stmt.setString(2, "d");
				stmt.executeUpdate();
			}
			
			
			con.close();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
}
