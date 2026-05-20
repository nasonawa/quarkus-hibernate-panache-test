package org.acme;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserService {
    private Connection connection;

    public void connectToDb(String dbUrl) throws SQLException {
        this.connection = DriverManager.getConnection(dbUrl);
    }

    public void createTable() throws SQLException {
        String sql = "CREATE TABLE IF NOT EXISTS users (" +
                     "id SERIAL PRIMARY KEY, " +
                     "name VARCHAR(255) NOT NULL, " +
                     "email VARCHAR(255) NOT NULL)";
        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
        }
    }

    public User create(User user) throws SQLException {
        String sql = "INSERT INTO users (name, email) VALUES (?, ?) RETURNING id";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    user.setId(rs.getLong("id"));
                }
            }
        }
        return user;
    }

    public User findById(Long id) throws SQLException {
        String sql = "SELECT id, name, email FROM users WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User();
                    user.setId(rs.getLong("id"));
                    user.setName(rs.getString("name"));
                    user.setEmail(rs.getString("email"));
                    return user;
                }
            }
        }
        return null;
    }

    public List<User> findAll() throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, name, email FROM users";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                User user = new User();
                user.setId(rs.getLong("id"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                users.add(user);
            }
        }
        return users;
    }

    public User update(User user) throws SQLException {
        String sql = "UPDATE users SET name = ?, email = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, user.getName());
            pstmt.setString(2, user.getEmail());
            pstmt.setLong(3, user.getId());
            pstmt.executeUpdate();
        }
        return user;
    }

    public void delete(Long id) throws SQLException {
        String sql = "DELETE FROM users WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setLong(1, id);
            pstmt.executeUpdate();
        }
    }

    public List<User> insertSampleUsers() throws SQLException {
        List<User> insertedUsers = new ArrayList<>();

        String[][] sampleData = {
            {"Alice Johnson", "alice.johnson@example.com"},
            {"Bob Williams", "bob.williams@example.com"},
            {"Carol Davis", "carol.davis@example.com"},
            {"David Brown", "david.brown@example.com"},
            {"Emma Wilson", "emma.wilson@example.com"},
            {"Frank Miller", "frank.miller@example.com"},
            {"Grace Taylor", "grace.taylor@example.com"},
            {"Henry Anderson", "henry.anderson@example.com"},
            {"Ivy Martinez", "ivy.martinez@example.com"},
            {"Jack Thompson", "jack.thompson@example.com"}
        };

        String sql = "INSERT INTO users (name, email) VALUES (?, ?) RETURNING id";

        for (String[] data : sampleData) {
            try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
                pstmt.setString(1, data[0]);
                pstmt.setString(2, data[1]);

                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        User user = new User();
                        user.setId(rs.getLong("id"));
                        user.setName(data[0]);
                        user.setEmail(data[1]);
                        insertedUsers.add(user);
                    }
                }
            }
        }

        return insertedUsers;
    }

    public void close() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }
}
