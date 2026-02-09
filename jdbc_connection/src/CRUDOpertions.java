import java.sql.*;
import java.util.Scanner;

public class CRUDOpertions {
    private static String url="jdbc:mysql://localhost:3306/employee";
    private static String username="root";
    private static String password="Harshu";
    public static void main(String[] args) {
        try {
            Connection connection = DriverManager.getConnection(url,username,password);
            Scanner scan = new Scanner(System.in);
            System.out.println("Connected to database successfully");
            String query="INSERT INTO details(name,salary) VALUES (?,?)";
            PreparedStatement preparedStatement = connection.prepareStatement(query);
            while(true) {
                System.out.println("Enter name of employee");
                String name = scan.nextLine();
                System.out.println("Enter salary of employee");
                double salary = scan.nextDouble();

                preparedStatement.setString(1, name);
                preparedStatement.setDouble(2, salary);


                int rowsAffected = preparedStatement.executeUpdate();
                if (rowsAffected > 0) {
                    System.out.println("Employee details updated successfully");
                } else {
                    System.out.println("Employee details updated failed");
                }
                System.out.print("Do you want to add another employee? (yes/no): ");
                String choice = scan.nextLine();
                if (choice.equalsIgnoreCase("no")) {
                    break;
                }

            }
                preparedStatement.close();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}