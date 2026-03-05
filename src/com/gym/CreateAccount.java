package com.gym;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.PreparedStatement;
import java.awt.*;

public class CreateAccount extends JFrame {
    private JPanel FramePanel;
    private JPanel NorthPanel;
    private JPanel EastPanel;
    private JPanel WestPanel;
    private JTextField nametextField;
    private JTextField lasttextField;
    private JTextField emailtextField;
    private JTextField numbertextField;
    private JLabel fnameLabel;
    private JLabel lnameLabel;
    private JLabel emailLabel;
    private JLabel phoneLabel;
    private JLabel nationalityLabel;
    private JComboBox nationComboBox;
    private JLabel genderLabel;
    private JComboBox comboBox2;
    private JTextField ageTextField;
    private JLabel ageLabel;
    private JPanel emergencyPanel;
    private JLabel emergencyLabel;
    private JTextField textField1;
    private JTextField textField2;
    private JLabel createAccount;
    private JLabel languageLabel;
    private JComboBox comboBox1;
    private JComboBox comboBox3;
    private JButton REGISTERButton;
    private JButton BACKButton;
    private JTextField textField6;
    private JTextField textField7;
    private JComboBox comboBox4;
    private JComboBox comboBox5;
    private JButton backButton;
    private JLabel contactLabel;
    private JLabel phone2Label;
    private JLabel relationshipLabel;
    private JLabel membershipLabel;
    private JLabel startLabel;
    private JLabel endLabel;
    private JLabel paymentLabel;


    // Optional reference to the parent home/dashboard window so we can return to it
    private dashboard parentHome = null;


    public CreateAccount() {
        setTitle("Create Account");
        if (FramePanel == null) {
            FramePanel = new JPanel(new BorderLayout(8, 8));
            JPanel center = new JPanel(new GridLayout(0, 2, 6, 6));

            center.add(new JLabel("First name:"));
            center.add(nametextField);
            center.add(new JLabel("Last name:"));
            center.add(lasttextField);
            center.add(new JLabel("Email:"));
            center.add(emailtextField);
            center.add(new JLabel("Phone:"));
            center.add(numbertextField);

            FramePanel.add(center, BorderLayout.CENTER);

            // Create bottom panel containing action buttons
            JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
            if (REGISTERButton == null) REGISTERButton = new JButton("REGISTER");
            if (backButton == null) backButton = new JButton("BACK");
            bottom.add(REGISTERButton);
            bottom.add(backButton);
            FramePanel.add(bottom, BorderLayout.SOUTH);
        }

        setContentPane(FramePanel);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
        FramePanel.setSize(500, 300);


        if (backButton != null) {
            backButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {

                    if (parentHome != null) {
                        parentHome.setVisible(true); // show the dashboard
                    } else {

                        Login.main();
                    }
                    dispose(); // close this form
                }
            });
        }

        // tells register button to validate input and attempt to insert into DB
        if (REGISTERButton != null) {
            REGISTERButton.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    registerUser(); // collect form data and insert into DB
                }
            });
        }
    }

    //  constructor so home can pass itself when opening this form
    public CreateAccount(dashboard parent) {
        this();               // call default constructor to build UI
        this.parentHome = parent; // save reference to parent for later use
    }

    private void registerUser() {
        // Read values from the form inputs (text fields / combo boxes).
        String fname = (nametextField != null) ? nametextField.getText().trim() : "";
        String lname = (lasttextField != null) ? lasttextField.getText().trim() : "";
        String email = (emailtextField != null) ? emailtextField.getText().trim() : "";
        String phone = (numbertextField != null) ? numbertextField.getText().trim() : "";
        String gender = (comboBox2 != null && comboBox2.getSelectedItem() != null) ? comboBox2.getSelectedItem().toString() : "";
        String nationality = (nationComboBox != null && nationComboBox.getSelectedItem() != null) ? nationComboBox.getSelectedItem().toString() : "";
        String age = (ageTextField != null) ? ageTextField.getText().trim() : "";
        String language = (comboBox1 != null && comboBox1.getSelectedItem() != null) ? comboBox1.getSelectedItem().toString() : "";
        String contactName = (textField1 != null) ? textField1.getText().trim() : "";
        String phoneNumber = (textField2 != null) ? textField2.getText().trim() : "";
        String relationship = (comboBox3 != null && comboBox3.getSelectedItem() != null) ? comboBox3.getSelectedItem().toString() : "";
        String membershipType = (comboBox4 != null && comboBox4.getSelectedItem() != null) ? comboBox4.getSelectedItem().toString() : "";
        String startTime = (textField6 != null) ? textField6.getText().trim() : "";
        String endTime = (textField7 != null) ? textField7.getText().trim() : "";
        String paymentMethod = (comboBox5 != null && comboBox5.getSelectedItem() != null) ? comboBox5.getSelectedItem().toString() : "";

        if (fname.isEmpty() || lname.isEmpty() || email.isEmpty() || phone.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter all required fields", "Try again", JOptionPane.ERROR_MESSAGE);
            return;
        }

        //  method that performs the DB insert
        Database db = new Database();
        Member newMember = new Member(
                fname, lname, email, phone, gender, nationality, age, language, contactName, phoneNumber, relationship, membershipType, startTime, endTime, paymentMethod
        );
        boolean success = db.createAccount(newMember);

        if (success) {
            JOptionPane.showMessageDialog(this, "User registered successfully.", "Success", JOptionPane.INFORMATION_MESSAGE);
            if (parentHome != null) {
                parentHome.setVisible(true);
                dispose();
            } else {
                Login.main();
                dispose();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Failed to add user.", "Error", JOptionPane.ERROR_MESSAGE);
        }

    }


    @Override
    public void setVisible(boolean a) {
        super.setVisible(a);
    }
}
