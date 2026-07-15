import java.sql.*;

public class DataDeletion {
    
    public static void main(String[] args) throws ClassNotFoundException, SQLException {
        
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "my987sql";
        Connection connection = DriverManager.getConnection(url, user, password);

        Statement statement= connection.createStatement();
        
        String sql = "DELETE FROM studentinfo WHERE id=2";
        int rowAffected = statement.executeUpdate(sql);

        if (rowAffected == 0)
            System.out.println("Unable to delete");
        else
            System.out.println("Deleted Successfully");

        statement.close();
        connection.close();
    }
}
