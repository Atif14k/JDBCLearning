import java.sql.*;


public class DataRetrieve {
    public static void main(String[] args) throws ClassNotFoundException, SQLException{
        
        Class.forName("com.mysql.cj.jdbc.Driver");

        String url = "jdbc:mysql://localhost:3306/jdbcdemo";
        String user = "root";
        String password = "my987sql";
        Connection connection = DriverManager.getConnection(url, user, password);

        Statement statement = connection.createStatement();
        
        String sql =  "SELECT * FROM studentinfo";
        ResultSet rs = statement.executeQuery(sql);

        while(rs.next()){
            // String fetchData = rs.getInt(1) + " " + rs.getString(2) + " " + rs.getInt(3) + " " + rs.getString(4);

            String fetchData = rs.getInt("id") + " " + rs.getString("name") + " " + 
            rs.getInt("age") + " " + rs.getString("city");
            System.out.println(fetchData);
        }

        rs.close();
        statement.close();
        connection.close();
    }
}
