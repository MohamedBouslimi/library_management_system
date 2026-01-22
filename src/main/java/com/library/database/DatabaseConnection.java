package com.library.database;

import java.sql.*;

public class DatabaseConnection {
    private static final String DB_URL = "jdbc:h2:./library_db";
    private static final String DB_USER = "admin";
    private static final String DB_PASSWORD = "admin";
    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.h2.Driver");
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("Database connection established successfully.");
            } catch (ClassNotFoundException e) {
                throw new SQLException("H2 Driver not found", e);
            }
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing database connection: " + e.getMessage());
        }
    }

    public static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Create Books table
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS books (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        isbn VARCHAR(20) UNIQUE NOT NULL,
                        title VARCHAR(255) NOT NULL,
                        author VARCHAR(255) NOT NULL,
                        publisher VARCHAR(255),
                        publication_year INT,
                        category VARCHAR(100),
                        total_copies INT DEFAULT 1,
                        available_copies INT DEFAULT 1,
                        price DECIMAL(10, 2),
                        date_added DATE
                    )
                    """);

            // Create Members table
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS members (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        member_id VARCHAR(50) UNIQUE NOT NULL,
                        name VARCHAR(255) NOT NULL,
                        email VARCHAR(255) UNIQUE NOT NULL,
                        phone VARCHAR(20),
                        address VARCHAR(500),
                        membership_date DATE,
                        membership_type VARCHAR(20),
                        is_active BOOLEAN DEFAULT TRUE,
                        fine_balance DECIMAL(10, 2) DEFAULT 0.00
                    )
                    """);

            // Create Transactions table
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS transactions (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        book_id INT NOT NULL,
                        member_id INT NOT NULL,
                        issue_date DATE NOT NULL,
                        due_date DATE NOT NULL,
                        return_date DATE,
                        status VARCHAR(20) DEFAULT 'ISSUED',
                        fine_amount DECIMAL(10, 2) DEFAULT 0.00,
                        notes VARCHAR(500),
                        FOREIGN KEY (book_id) REFERENCES books(id),
                        FOREIGN KEY (member_id) REFERENCES members(id)
                    )
                    """);

            // Create Librarians table
            stmt.execute("""
                    CREATE TABLE IF NOT EXISTS librarians (
                        id INT AUTO_INCREMENT PRIMARY KEY,
                        employee_id VARCHAR(50) UNIQUE NOT NULL,
                        name VARCHAR(255) NOT NULL,
                        email VARCHAR(255) UNIQUE NOT NULL,
                        phone VARCHAR(20),
                        username VARCHAR(50) UNIQUE NOT NULL,
                        password VARCHAR(255) NOT NULL,
                        hire_date DATE,
                        is_active BOOLEAN DEFAULT TRUE,
                        role VARCHAR(50) DEFAULT 'LIBRARIAN'
                    )
                    """);

            System.out.println("Database tables initialized successfully.");

            // Insert default admin librarian if not exists
            String checkAdmin = "SELECT COUNT(*) FROM librarians WHERE username = 'admin'";
            try (ResultSet rs = stmt.executeQuery(checkAdmin)) {
                if (rs.next() && rs.getInt(1) == 0) {
                    stmt.execute("""
                            INSERT INTO librarians (employee_id, name, email, phone, username, password, hire_date, role)
                            VALUES ('EMP001', 'Admin User', 'admin@library.com', '1234567890', 'admin', 'admin123', CURRENT_DATE, 'ADMIN')
                            """);
                    System.out.println("Default admin account created (username: admin, password: admin123)");
                }
            }

        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

