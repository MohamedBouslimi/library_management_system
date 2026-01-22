package com.library.dao;

import com.library.database.DatabaseConnection;
import com.library.model.Librarian;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LibrarianDAO {

    public int addLibrarian(Librarian librarian) throws SQLException {
        String sql = """
                INSERT INTO librarians (employee_id, name, email, phone, username, password, 
                                        hire_date, is_active, role)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            pstmt.setString(1, librarian.getEmployeeId());
            pstmt.setString(2, librarian.getName());
            pstmt.setString(3, librarian.getEmail());
            pstmt.setString(4, librarian.getPhone());
            pstmt.setString(5, librarian.getUsername());
            pstmt.setString(6, librarian.getPassword());
            pstmt.setDate(7, Date.valueOf(librarian.getHireDate()));
            pstmt.setBoolean(8, librarian.isActive());
            pstmt.setString(9, librarian.getRole());

            int affectedRows = pstmt.executeUpdate();
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int id = generatedKeys.getInt(1);
                        librarian.setId(id);
                        return id;
                    }
                }
            }
        }
        return -1;
    }

    public Librarian getLibrarianById(int id) throws SQLException {
        String sql = "SELECT * FROM librarians WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractLibrarianFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public Librarian getLibrarianByUsername(String username) throws SQLException {
        String sql = "SELECT * FROM librarians WHERE username = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractLibrarianFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public Librarian authenticate(String username, String password) throws SQLException {
        String sql = "SELECT * FROM librarians WHERE username = ? AND password = ? AND is_active = TRUE";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, username);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return extractLibrarianFromResultSet(rs);
                }
            }
        }
        return null;
    }

    public List<Librarian> getAllLibrarians() throws SQLException {
        List<Librarian> librarians = new ArrayList<>();
        String sql = "SELECT * FROM librarians ORDER BY name";

        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                librarians.add(extractLibrarianFromResultSet(rs));
            }
        }
        return librarians;
    }

    public boolean updateLibrarian(Librarian librarian) throws SQLException {
        String sql = """
                UPDATE librarians SET employee_id = ?, name = ?, email = ?, phone = ?, 
                                      username = ?, password = ?, is_active = ?, role = ?
                WHERE id = ?
                """;

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, librarian.getEmployeeId());
            pstmt.setString(2, librarian.getName());
            pstmt.setString(3, librarian.getEmail());
            pstmt.setString(4, librarian.getPhone());
            pstmt.setString(5, librarian.getUsername());
            pstmt.setString(6, librarian.getPassword());
            pstmt.setBoolean(7, librarian.isActive());
            pstmt.setString(8, librarian.getRole());
            pstmt.setInt(9, librarian.getId());

            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean deleteLibrarian(int id) throws SQLException {
        String sql = "DELETE FROM librarians WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    private Librarian extractLibrarianFromResultSet(ResultSet rs) throws SQLException {
        Librarian librarian = new Librarian();
        librarian.setId(rs.getInt("id"));
        librarian.setEmployeeId(rs.getString("employee_id"));
        librarian.setName(rs.getString("name"));
        librarian.setEmail(rs.getString("email"));
        librarian.setPhone(rs.getString("phone"));
        librarian.setUsername(rs.getString("username"));
        librarian.setPassword(rs.getString("password"));
        librarian.setHireDate(rs.getDate("hire_date").toLocalDate());
        librarian.setActive(rs.getBoolean("is_active"));
        librarian.setRole(rs.getString("role"));
        return librarian;
    }
}

