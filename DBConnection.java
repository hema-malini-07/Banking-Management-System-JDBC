
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://localhost:3306/banking_db";

    private static final String USER = "root";

    private static final String PASSWORD = "geetha@2011db";

    public static Connection getConnection() {

        try {
            Connection con =
                DriverManager.getConnection(URL, USER, PASSWORD);

            return con;

        } catch (SQLException e) {
            System.out.println("Database Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
}
