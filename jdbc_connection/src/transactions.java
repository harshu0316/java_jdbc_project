import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class transactions {
    private static String url="jdbc:mysql://localhost:3306/project";
    private static String user="root";
    private static String password="Harshu";
    public static void main(String[] args) {

        try {
            Connection connection = DriverManager.getConnection(url,user,password);
            connection.setAutoCommit(false);
            System.out.println("Connected to database successfully");
            // Debit Query
            String Debitquery = "UPDATE transaction SET balance = balance - ? WHERE id = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(Debitquery);
            preparedStatement.setInt(1, 3000);
            preparedStatement.setInt(2, 2);
           int affected= preparedStatement.executeUpdate();

            //Credit Query
            String Creditquery = "UPDATE transaction SET balance =balance + ? WHERE id = ?";
            PreparedStatement preparedStatement1 = connection.prepareStatement(Creditquery);
            preparedStatement1.setInt(1, 5000);
            preparedStatement1.setInt(2, 1);
            int accreditations= preparedStatement1.executeUpdate();

           if(affected>0 && accreditations>0){
            connection.commit();
               System.out.println("Transaction Commited successfully");
           }
           else {
            connection.rollback();
               System.out.println("Transaction failed");
           }



        } catch (SQLException e) {
            System.out.println(e.getMessage());        }


    }
}
