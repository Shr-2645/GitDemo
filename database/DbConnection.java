package database;

import java.sql.*;
import java.util.Scanner;
    import java.sql.*;
import java.util.Scanner;

    public class DbConnection {
        static Connection connection;

        static {
            try {
                connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/march2025", "root", "Psycho@2645");
            } catch(SQLException e) {
                throw new RuntimeException(e);
            }

            }
       public  static void SelectQuery() throws SQLException {
            Statement statement = connection.createStatement();
            ResultSet resultset = statement.executeQuery("select Department_Id, Dept_Name, Dept_Head from Department");
            System.out.println(resultset);
            System.out.println("Department_Id \t Dept_Name \t Dept_Head");
            while (resultset.next()) {
                System.out.println(resultset.getInt("Department_Id") + "\t" +
                        resultset.getString("Dept_Name") + "\t" +
                        resultset.getString("Dept_Head"));
            }
        }

    public static void deleteQuery() throws SQLException{
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter department id to delete: ");
        Integer departmentId = sc.nextInt();
        PreparedStatement preparedStatement =
                connection.prepareStatement("Delete From Department Where Department_Id = ?");
        preparedStatement.setInt(1,departmentId);
        int noOfRowsAffected = preparedStatement.executeUpdate();
        if(noOfRowsAffected > 0) {
            System.out.println("Department deleted successfully.");
        } else {
            System.out.println("Error occurred while deleting department.");
        }

    }

    public static void insertQuery() throws SQLException {
        PreparedStatement pstmt = connection.prepareStatement(
                "Insert Into Department(DEPT_Name, DEPT_Head) Values(?, ?)"
        );
        pstmt.setString(2, "Binod Adhikari");
        pstmt.setString(1, "Biology");
        int noOfRowsAffected = pstmt.executeUpdate();
        if(noOfRowsAffected > 0) {
            System.out.println("Department saved successfully");
        } else {
            System.out.println("Error occurred while saving department");
        }
    }

    public static void updateQuery()  throws SQLException {
        PreparedStatement pstmt = connection.prepareStatement ("Update Department Set Dept_Head = ? Where Department_Id=?"
        );
        pstmt.setString(1, "Alex Rai");
        pstmt.setInt(2, 4);
        int noOfRowsAffected = pstmt.executeUpdate();
        if(noOfRowsAffected > 0) {
            System.out.println("Department updated successfully");
        } else {
            System.out.println("Error occurred while updating database");
        }
    }

    public static void dropQuery() throws SQLException {
        Statement statement = connection.createStatement();
        statement.execute("Drop Table Account");
        System.out.println("Account table dropped successfully");
    }

    //Connect to mySQL database
    public static void main(String[] args) throws SQLException {
        System.out.println("Connecting to database.....");
       // SelectQuery();
        //deleteQuery();
        //insertQuery();
       // updateQuery();
       dropQuery();

    }
    }


  /*  public void main() {
    }*/


