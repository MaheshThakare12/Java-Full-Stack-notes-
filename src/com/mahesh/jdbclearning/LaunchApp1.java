
package com.mahesh.jdbclearning;

import java.sql.*;

public class LaunchApp1 {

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

        String sql= "INSERT INTO studentinfo(id , sname , sage , scity ) VALUES (2, 'mahesh', 19 , 'pune')";
		// execute query 
        int rowsaffected = statement.executeUpdate(sql);
        //process the result 
        if(rowsaffected == 0 ) {
        	System.out.println("unable to insert the data "); 
        } else {
        	System.out.println("data inserted successfully !! ");
        }
        
        // close the resources
        statement.close();
        connect.close();
    }
}
