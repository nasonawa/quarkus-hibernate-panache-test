package org.acme;

import java.sql.SQLException;
import java.util.List;

public class App {
    public static void main(String[] args) {
        String dbUrl = "jdbc:postgresql://localhost:5432/testdb?user=postgres&password=postgres";
        UserService userService = new UserService();

        try {
            
            System.out.println("=== Connecting to Database ===");
            userService.connectToDb(dbUrl);
            System.out.println("Connected successfully!");

            System.out.println("\n=== Creating Table ===");
            userService.createTable();
            System.out.println("Table created successfully!");
            
            System.out.println("=== Initialize Data to Database ===");
            List<User> IntialUsers = userService.insertSampleUsers();
            for (User user : IntialUsers) {
                System.out.println("  - " + user);
            }

            System.out.println("\n=== CREATE: Creating new users ===");
            User user1 = new User(null, "John Doe", "john@example.com");
            user1 = userService.create(user1);
            System.out.println("Created: " + user1);

            User user2 = new User(null, "Jane Smith", "jane@example.com");
            user2 = userService.create(user2);
            System.out.println("Created: " + user2);

            System.out.println("\n=== READ: Finding user by ID ===");
            User foundUser = userService.findById(user1.getId());
            System.out.println("Found: " + foundUser);

            System.out.println("\n=== READ: Finding all users ===");
            List<User> allUsers = userService.findAll();
            System.out.println("Total users: " + allUsers.size());
            for (User user : allUsers) {
                System.out.println("  - " + user);
            }

            System.out.println("\n=== UPDATE: Updating user ===");
            user1.setName("John Updated");
            user1.setEmail("john.updated@example.com");
            userService.update(user1);
            System.out.println("Updated: " + user1);

            User updatedUser = userService.findById(user1.getId());
            System.out.println("Verified: " + updatedUser);

            System.out.println("\n=== DELETE: Deleting user ===");
            System.out.println("Deleting user with ID: " + user2.getId());
            userService.delete(user2.getId());

            System.out.println("\n=== Verifying deletion ===");
            allUsers = userService.findAll();
            System.out.println("Remaining users: " + allUsers.size());
            for (User user : allUsers) {
                System.out.println("  - " + user);
            }

            System.out.println("\n=== Operation completed successfully! ===");

        } catch (SQLException e) {
            System.err.println("Database error occurred: " + e.getMessage());
            e.printStackTrace();
        } finally {
            try {
                userService.close();
                System.out.println("\nDatabase connection closed.");
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
