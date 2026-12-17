
package com.mahesh.jdbclearning;

import java.sql.*;

public class LaunchApp4 {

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
        String sql = "DELETE FROM studentinfo where id =2 " ;
        int rowsAffected = statement.executeUpdate(sql);
        //process the result 
        if(rowsAffected == 0 ) {
        	System.out.println("unable to delete the data "); 
        } else {
        	System.out.println("data deleted successfully !! ");
        }
        // close the resources
        statement.close();
        connect.close();
    }
}
