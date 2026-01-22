package com.library;

import com.library.database.DatabaseConnection;
import com.library.ui.LibraryManagementUI;

public class LibraryApplication {
    public static void main(String[] args) {
        try {
            // Initialize database
            System.out.println("Initializing Library Management System...");
            DatabaseConnection.initializeDatabase();

            // Start the UI
            LibraryManagementUI ui = new LibraryManagementUI();
            ui.start();

            // Close database connection on exit
            DatabaseConnection.closeConnection();

        } catch (Exception e) {
            System.err.println("Fatal error starting application: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

