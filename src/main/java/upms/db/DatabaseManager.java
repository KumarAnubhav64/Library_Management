package upms.db;

import java.sql.*;

public class DatabaseManager {
    private static final String DB_URL = "jdbc:sqlite:src/main/resources/upms/app.db";
    private static Connection conn;

    public static void init() throws SQLException {
        conn = DriverManager.getConnection(DB_URL);
        Statement stmt = conn.createStatement();
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS users (id INTEGER PRIMARY KEY AUTOINCREMENT, username TEXT UNIQUE, password TEXT, role TEXT)");
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS projects (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, description TEXT, deadline TEXT, supervisor_id INTEGER, student_id INTEGER, status TEXT)");
        // Library tables
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS books (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT, author TEXT, isbn TEXT UNIQUE, total_copies INTEGER, available_copies INTEGER)");
        stmt.executeUpdate("CREATE TABLE IF NOT EXISTS borrow_records (id INTEGER PRIMARY KEY AUTOINCREMENT, user_id INTEGER, book_id INTEGER, borrow_date TEXT, return_date TEXT, returned INTEGER DEFAULT 0, FOREIGN KEY(user_id) REFERENCES users(id), FOREIGN KEY(book_id) REFERENCES books(id))");

        // Remove all users and add default admin
        stmt.executeUpdate("DELETE FROM users");
        String adminHash = org.mindrot.jbcrypt.BCrypt.hashpw("admin123", org.mindrot.jbcrypt.BCrypt.gensalt(10));
        PreparedStatement insertAdmin = conn.prepareStatement("INSERT INTO users (username, password, role) VALUES (?, ?, ?)");
        insertAdmin.setString(1, "admin");
        insertAdmin.setString(2, adminHash);
        insertAdmin.setString(3, "ADMIN");
        insertAdmin.executeUpdate();
        insertAdmin.close();

        stmt.close();
    }

    public static Connection getConnection() {
        return conn;
    }
}
