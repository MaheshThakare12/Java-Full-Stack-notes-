
package com.mahesh.jdbclearning;

import java.sql.*;

public class LaunchApp3 {

    public static void main(String[] args) throws ClassNotFoundException , SQLException{

        // Load and register the MySQL driver
        Class.forName("com.mysql.cj.jdbc.Driver");
        
        // Establish database connection
        String url="jdbc:mysql://127.0.0.1:3306/jdbclearning" ;
        String user ="root";
        String password="2925";
        Connection connect = DriverManager.getConnection(url , user ,password);
        
        // creating statement 
        Statement statement = connect.createStatement();

		// execute query 
        String sql = "SELECT * FROM jdbclearning.studentinfo;";
        ResultSet rs =  statement.executeQuery(sql);
        //process the result 
        while(rs.next()) {
        	System.out.println(rs.getInt(1) + " | " + rs.getString(2) + " | " + rs.getInt(3) + " | " + rs.getString(4));
        }
        
        // close the resources
        rs.close();
        statement.close();
        connect.close();
    }
}
