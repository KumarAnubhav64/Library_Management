package upms.db;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import upms.model.BorrowRecord;

public class BorrowRecordDAO {
    public static void borrowBook(int userId, int bookId) throws SQLException {
        String sql = "INSERT INTO borrow_records (user_id, book_id, borrow_date, returned) VALUES (?, ?, ?, 0)";
        try (PreparedStatement stmt = DatabaseManager.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, userId);
            stmt.setInt(2, bookId);
            stmt.setString(3, LocalDate.now().toString());
            stmt.executeUpdate();
        }
        // Decrement available_copies
        try (PreparedStatement stmt = DatabaseManager.getConnection().prepareStatement("UPDATE books SET available_copies = available_copies - 1 WHERE id = ? AND available_copies > 0")) {
            stmt.setInt(1, bookId);
            stmt.executeUpdate();
        }
    }

    public static void returnBook(int recordId) throws SQLException {
        String sql = "UPDATE borrow_records SET return_date=?, returned=1 WHERE id=?";
        try (PreparedStatement stmt = DatabaseManager.getConnection().prepareStatement(sql)) {
            stmt.setString(1, LocalDate.now().toString());
            stmt.setInt(2, recordId);
            stmt.executeUpdate();
        }
        // Increment available_copies
        try (PreparedStatement stmt = DatabaseManager.getConnection().prepareStatement("UPDATE books SET available_copies = available_copies + 1 WHERE id = (SELECT book_id FROM borrow_records WHERE id = ?)")) {
            stmt.setInt(1, recordId);
            stmt.executeUpdate();
        }
    }

    public static List<BorrowRecord> getBorrowRecordsForUser(int userId) throws SQLException {
        List<BorrowRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM borrow_records WHERE user_id=?";
        try (PreparedStatement stmt = DatabaseManager.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                records.add(new BorrowRecord(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("book_id"),
                    LocalDate.parse(rs.getString("borrow_date")),
                    rs.getString("return_date") != null ? LocalDate.parse(rs.getString("return_date")) : null,
                    rs.getInt("returned") == 1
                ));
            }
        }
        return records;
    }

    public static List<BorrowRecord> getAllBorrowRecords() throws SQLException {
        List<BorrowRecord> records = new ArrayList<>();
        String sql = "SELECT * FROM borrow_records";
        try (Statement stmt = DatabaseManager.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                records.add(new BorrowRecord(
                    rs.getInt("id"),
                    rs.getInt("user_id"),
                    rs.getInt("book_id"),
                    LocalDate.parse(rs.getString("borrow_date")),
                    rs.getString("return_date") != null ? LocalDate.parse(rs.getString("return_date")) : null,
                    rs.getInt("returned") == 1
                ));
            }
        }
        return records;
    }
}