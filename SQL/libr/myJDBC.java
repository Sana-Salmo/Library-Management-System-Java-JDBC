import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class myJDBC {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/librarypro";
        String user ="sana";
        String password = "";

        try (Connection connection = DriverManager.getConnection(url, user, password)) {
            System.out.println("The database has been connected");
        } catch (SQLException e) {
            System.err.println("Database connection failed");
            e.printStackTrace();
 }
}
}
