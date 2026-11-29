package StudentArrayListManagement;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {

        try {

            String url =
                "jdbc:mysql://localhost:3306/student_arraylist_db";

            String username = "root";
            String password = "MT0322152007";

            return DriverManager.getConnection(
                url, username, password
            );

        } catch (Exception e) {

            System.out.println("Database Connection Failed!");
            e.printStackTrace();

            return null;
        }
    }
}