package com.gym;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Database {

    private static final Logger LOGGER = Logger.getLogger(Database.class.getName());

    private static final String DB_URL = "jdbc:mysql://localhost:3306/gym management";
    private static final String DB_USERNAME = "root";
    private static final String DB_PASSWORD = "";
    private Connection dbConnection;

    public Database() {
        try {
            Connection conn = DriverManager.getConnection(
                    DB_URL, DB_USERNAME, DB_PASSWORD
            );
            LOGGER.info("Connected successfully to database: " + DB_URL);
            dbConnection = conn; // Store the connection for later use
        } catch (Exception e) {
            // Log the exception instead of printing stack trace
            LOGGER.log(Level.SEVERE, "Failed to connect to database: " + DB_URL, e);
        }
    }


    // Create Account
    public boolean createAccount(Member member) {
        // Implement the logic to insert a new member into the database
        // You can use PreparedStatement to safely insert data and prevent SQL injection
        // Use parameter placeholders (?) for a PreparedStatement
        String query = "INSERT INTO `member` (`fname`, `lname`, `email`, `phone`, `gender`, `nationality`, `age`, `language`, `contactName`, `phoneNumber`, `relationship`, `membershipType`, `startTime`, `endTime`, `paymentMethod`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";

        if (dbConnection == null) {
            LOGGER.severe("Database connection is null. Cannot create account.");
            return false;
        }

        try (PreparedStatement statement = dbConnection.prepareStatement(query)) {
            statement.setString(1, member.fname);
            statement.setString(2, member.lname);
            statement.setString(3, member.email);
            statement.setString(4, member.phone);
            statement.setString(5, member.gender);
            statement.setString(6, member.nationality);
            statement.setString(7, member.age);
            statement.setString(8, member.language);
            statement.setString(9, member.contactName);
            statement.setString(10, member.phoneNumber);
            statement.setString(11, member.relationship);
            statement.setString(12, member.membershipType);
            statement.setString(13, member.startTime);
            statement.setString(14, member.endTime);
            statement.setString(15, member.paymentMethod);

            int rows = statement.executeUpdate();
            LOGGER.info("Inserted " + rows + " row(s) into member table");
            return rows > 0; // Return true if the insert was successful

        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to insert member into database. Query: " + query, e);
            return false; // Return false if there was an error
        }
    }

}
