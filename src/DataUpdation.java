import java.sql.*;

public class DataUpdation {

    public static void main(String[] args) throws ClassNotFoundException, SQLException {
      
            Class.forName("com.mysql.cj.jdbc.Driver");

            String url = "jdbc:mysql://localhost:3306/jdbcdemo";
            String user = "root";
            String password = "my987sql";
            Connection connect = DriverManager.getConnection(url, user, password);

            Statement statement = connect.createStatement();

            String sql = "UPDATE studentinfo set name='khaaan' , age=20 where id=2";
            int rowAffected = statement.executeUpdate(sql);

            if (rowAffected == 0)
                System.out.println("Unable to update");
            else
                System.out.println("Updated Successfully");

            statement.close();
            connect.close();

    }
}
