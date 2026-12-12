
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDAO {

    // Add Transaction
    public void addTransaction(String number, String type,
                               double amount) {

        String sql = "INSERT INTO transactions "
                   + "(account_number, transaction_type, amount) "
                   + "VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, number);
            ps.setString(2, type);
            ps.setDouble(3, amount);

            ps.executeUpdate();

            System.out.println("Transaction Saved!");

        } catch (SQLException e) {
            System.out.println("Transaction Error: " + e.getMessage());
        }
    }

    // View Transaction History
    public void viewTransactions(String number) {

        String sql = "SELECT * FROM transactions "
                   + "WHERE account_number = ? "
                   + "ORDER BY transaction_date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, number);

            try (ResultSet rs = ps.executeQuery()) {

                System.out.println("\n--- Transaction History ---");

                boolean found = false;

                while (rs.next()) {
                    found = true;

                    System.out.println("Type: " +
                        rs.getString("transaction_type"));

                    System.out.println("Amount: Rs. " +
                        rs.getDouble("amount"));

                    System.out.println("Date: " +
                        rs.getTimestamp("transaction_date"));

                    System.out.println("----------------------");
                }

                if (!found) {
                    System.out.println("No Transactions Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
