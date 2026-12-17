
package com.mahesh.jdbclearning;

import java.sql.*;

public class LaunchApp2 {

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
        String sql = "UPDATE studentinfo set  sage= 24 where id = 2 ";
        int rowsaffected = statement.executeUpdate(sql);
        //process the result 
        if(rowsaffected == 0 ) {
        	System.out.println("unable to update the data "); 
        } else {
        	System.out.println("data updated successfully !! ");
        }
        
        // close the resources
        statement.close();
        connect.close();
    }
}
