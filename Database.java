import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.SQLException;
public class Database{
    public static void main(String[] args) throws SQLException{
    System.out.println("Connecting to database");
    Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/Jan24","root","password");
    System.out.println(connection);




    }






}
