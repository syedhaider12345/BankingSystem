package com.banking.dao;
import com.banking.util.DBUtil;
import com.banking.exception.BankingException;
import java.sql.*;

public class AccountDAO {
    public void createAccount(long accNum, String name, String email, String phone, String type, double initialBalance) throws Exception {
        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            try {
                String custSql = "INSERT INTO customers (full_name, email, phone_number) VALUES (?, ?, ?)";
                PreparedStatement ps1 = conn.prepareStatement(custSql, Statement.RETURN_GENERATED_KEYS);
                ps1.setString(1, name);
                ps1.setString(2, email);
                ps1.setString(3, phone);
                ps1.executeUpdate();
                
                ResultSet rs = ps1.getGeneratedKeys();
                int custId = 0;
                if(rs.next()) custId = rs.getInt(1);

                String accSql = "INSERT INTO accounts (account_number, customer_id, account_type, balance) VALUES (?, ?, ?, ?)";
                PreparedStatement ps2 = conn.prepareStatement(accSql);
                ps2.setLong(1, accNum);
                ps2.setInt(2, custId);
                ps2.setString(3, type);
                ps2.setDouble(4, initialBalance);
                ps2.executeUpdate();
                
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    public void updateBalance(long accNum, double amount, String type) throws Exception {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, amount);
            pstmt.setLong(2, accNum);
            if (pstmt.executeUpdate() == 0) throw new BankingException("Account not found");
            recordTransaction(accNum, type, Math.abs(amount));
        }
    }

    public double getBalance(long accNum) throws Exception {
        String sql = "SELECT balance FROM accounts WHERE account_number = ?";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, accNum);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) return rs.getDouble("balance");
            throw new BankingException("Account not found");
        }
    }

    private void recordTransaction(long accNum, String type, double amount) throws SQLException {
        String sql = "INSERT INTO transactions (account_number, transaction_type, amount) VALUES (?, ?, ?)";
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setLong(1, accNum);
            pstmt.setString(2, type);
            pstmt.setDouble(3, amount);
            pstmt.executeUpdate();
        }
    }
}
