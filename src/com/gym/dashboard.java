package com.gym;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class dashboard extends JFrame {

    private JPanel FramePanel;
    private JLabel titleLabel;
    private JButton addMemberButton;
    private JButton refreshButton;
    private JButton logoutButton;
    private JTable table;
    private DefaultTableModel model;

    public dashboard() {

        setTitle("Gym Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 500);
        setLocationRelativeTo(null);

        FramePanel = new JPanel(new BorderLayout(10, 10));

        // ===== TOP =====
        JPanel top = new JPanel(new FlowLayout(FlowLayout.CENTER));
        titleLabel = new JLabel("Dashboard");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 24));
        top.add(titleLabel);
        FramePanel.add(top, BorderLayout.NORTH);

        // TABLE
        String[] columns = {
                "fname", "lname", "email", "phone", "gender",
                "nationality", "age", "language", "contactName",
                "phoneNumber", "relationship", "membershipType",
                "startTime", "endTime", "paymentMethod"
        };

        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        FramePanel.add(scrollPane, BorderLayout.CENTER);

        //  BOTTOM BUTTONS
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        addMemberButton = new JButton("Add Member");
        refreshButton = new JButton("Refresh");
        logoutButton = new JButton("Logout");

        bottom.add(addMemberButton);
        bottom.add(refreshButton);
        bottom.add(logoutButton);

        FramePanel.add(bottom, BorderLayout.SOUTH);

        setContentPane(FramePanel);

        loadMembers();

        // Refresh button
        refreshButton.addActionListener(e -> loadMembers());

        // Add Member
        addMemberButton.addActionListener(e -> {
            CreateAccount ca = new CreateAccount(this);
            ca.setVisible(true);
            this.setVisible(false);
        });

        // Logout
        logoutButton.addActionListener(e -> dispose());
    }

    // LOAD DATA METHOD OUTSIDE CONSTRUCTOR
    private void loadMembers() {

        model.setRowCount(0);

        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gym management",
                "root",
                "");
             PreparedStatement ps = con.prepareStatement("SELECT * FROM member");
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                model.addRow(new Object[]{
                        rs.getString("fname"),
                        rs.getString("lname"),
                        rs.getString("email"),
                        rs.getString("phone"),
                        rs.getString("gender"),
                        rs.getString("nationality"),
                        rs.getString("age"),
                        rs.getString("language"),
                        rs.getString("contactName"),
                        rs.getString("phoneNumber"),
                        rs.getString("relationship"),
                        rs.getString("membershipType"),
                        rs.getString("startTime"),
                        rs.getString("endTime"),
                        rs.getString("paymentMethod")
                });

            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Database Error: " + e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Unexpected Error: " + e.getMessage());
        }
    }
    }

