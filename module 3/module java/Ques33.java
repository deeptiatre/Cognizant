import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Statement;

public class Ques33 {
    private static final String URL = "jdbc:sqlite:bank.db";

    public static void main(String[] args) {
        try (Connection conn = DriverManager.getConnection(URL);
             Statement stmt = conn.createStatement()) {
            stmt.execute("CREATE TABLE IF NOT EXISTS accounts (id INT PRIMARY KEY, balance DOUBLE)");
            stmt.execute("INSERT OR IGNORE INTO accounts (id, balance) VALUES (1, 1000.0)");
            stmt.execute("INSERT OR IGNORE INTO accounts (id, balance) VALUES (2, 500.0)");
        } catch (Exception e) {
            e.printStackTrace();
        }
        transfer(1, 2, 200.0);
    }

    public static void transfer(int fromId, int toId, double amount) {
        Connection conn = null;
        PreparedStatement debit = null;
        PreparedStatement credit = null;
        try {
            conn = DriverManager.getConnection(URL);
            conn.setAutoCommit(false);

            debit = conn.prepareStatement("UPDATE accounts SET balance = balance - ? WHERE id = ? AND balance >= ?");
            debit.setDouble(1, amount);
            debit.setInt(2, fromId);
            debit.setDouble(3, amount);
            int r1 = debit.executeUpdate();

            if (r1 == 0) {
                throw new Exception("Insufficient balance");
            }

            credit = conn.prepareStatement("UPDATE accounts SET balance = balance + ? WHERE id = ?");
            credit.setDouble(1, amount);
            credit.setInt(2, toId);
            int r2 = credit.executeUpdate();

            if (r2 == 0) {
                throw new Exception("Account not found");
            }

            conn.commit();
            System.out.println("Transfer successful");
        } catch (Exception e) {
            System.out.println("Transfer failed: " + e.getMessage());
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        } finally {
            try {
                if (debit != null) debit.close();
                if (credit != null) credit.close();
                if (conn != null) conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
