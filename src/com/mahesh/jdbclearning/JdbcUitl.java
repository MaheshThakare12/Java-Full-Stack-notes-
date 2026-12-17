package com.mahesh.jdbclearning;
import java.sql.*;
public class JdbcUitl {
	
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static Connection getConnection() throws SQLException {
		// Establish database connection
        String url = "jdbc:mysql://127.0.0.1:3306/jdbclearning";
        String user = "root";
        String password = "2925";

       return DriverManager.getConnection(url, user, password);
	}
	
	public static void closeConnection(Connection connect , Statement statement ) { 
	{
		 
            try {
				statement.close();
	            connect.close();

			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
        

        
	}
}
}
