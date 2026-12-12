
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AccountDAO {

    // Create Account
    public boolean createAccount(String name, String number) {

        String sql = "INSERT INTO accounts "
                   + "(account_holder, account_number, balance) "
                   + "VALUES (?, ?, 0)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.setString(2, number);

            ps.executeUpdate();
            System.out.println("Account Created Successfully!");
            return true;

        } catch (SQLException e) {
            System.out.println("Account Creation Failed: " + e.getMessage());
            return false;
        }
    }

    // View All Accounts
    public void viewAccounts() {

        String sql = "SELECT * FROM accounts";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println("----------------------");
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("account_holder"));
                System.out.println("Account Number: " +
                                   rs.getString("account_number"));
                System.out.println("Balance: Rs. " +
                                   rs.getDouble("balance"));
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Deposit Money
    public boolean depositMoney(String number, double amount) {

        String sql = "UPDATE accounts SET balance = balance + ? "
                   + "WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setString(2, number);

            if (ps.executeUpdate() > 0) {
                System.out.println("Deposit Successful!");
                return true;
            }

            System.out.println("Account Not Found!");
            return false;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // Withdraw Money
    public boolean withdrawMoney(String number, double amount) {

        String sql = "UPDATE accounts SET balance = balance - ? "
                   + "WHERE account_number = ? AND balance >= ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, amount);
            ps.setString(2, number);
            ps.setDouble(3, amount);

            if (ps.executeUpdate() > 0) {
                System.out.println("Withdrawal Successful!");
                return true;
            }

            System.out.println("Account Not Found or Insufficient Balance!");
            return false;

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
            return false;
        }
    }

    // Check Balance
    public void checkBalance(String number) {

        String sql = "SELECT balance FROM accounts WHERE account_number = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, number);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.printf("Current Balance: Rs. %.2f%n",
                                      rs.getDouble("balance"));
                } else {
                    System.out.println("Account Not Found!");
                }
            }

        } catch (SQLException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
