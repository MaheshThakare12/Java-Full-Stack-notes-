
package com.mahesh.jdbclearning;

import java.sql.*;

public class LaunchApp5 {

    public static void main(String[] args) {

        Connection connect = null;
        Statement statement = null;
        ResultSet rs = null;

        // Load and register the MySQL driver
        try {
        	connect = JdbcUitl.getConnection();
            

            

            // Creating statement
            statement = connect.createStatement();

            // Execute query
            String sql = "SELECT * FROM jdbclearning.studentinfo";

            boolean status = statement.execute(sql);

            // Process the result
            if (status) {

                rs = statement.getResultSet();

                while (rs.next()) {

                    System.out.println(
                        rs.getInt(1) + " | " +
                        rs.getString(2) + " | " +
                        rs.getInt(3) + " | " +
                        rs.getString(4)
                    );
                }

            } else {

                int rowsAffected = statement.getUpdateCount();

                if (rowsAffected == 0) {
                    System.out.println("Unable to delete the data");
                } else {
                    System.out.println("Data deleted successfully!");
                }
            }

        }catch (SQLException e) {

            e.printStackTrace();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            // Close resources
            try {

                if (rs != null) {
                    rs.close();
                }
                JdbcUitl.closeConnection(connect, statement);

                

            } catch (SQLException e) {

                e.printStackTrace();
            }
        }
    }
}
