

import java.sql.*;

public class DataCreation {
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        
        //Step1: Loading the Drivers
        Class.forName("com.mysql.cj.jdbc.Driver");

        //Step2: Establish the connection
        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "my987sql";
        Connection connect = DriverManager.getConnection(url, user, password);

        //Step3: Create the Statement
        Statement statement = connect.createStatement();

        //Step4: Execute the Query
        String sql = "INSERT INTO studentinfo (id, name, age, city) VALUES(2, 'Khan', 20, 'Lko')";
        int rowAffected = statement.executeUpdate(sql);

        //Step5: Process Result
        if (rowAffected == 0)
            System.out.println("Unable to Insert");
        else
            System.out.println("Insertion Successsful");

        //Step6: Close the resources
        statement.close();
        connect.close();

    }
}
