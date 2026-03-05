package com.gym;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class Login {
    private JPanel FramePanel;
    private JPanel WestPanel;
    private JPanel NorthPanel;
    private JPanel EastPanel;
    private JButton createAccountButton;
    private JTextField UserNameTextField;
    private JLabel CenterPanel;
    private JTextField PasswordTextField;
    private JButton LOGINButton;
    private JLabel userName;
    private JLabel password;

    // Add a frame field so action listeners can show/hide the window
    public JFrame frame;

    public Login() {

        LOGINButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if(UserNameTextField.getText().equals("gym") && PasswordTextField.getText().equals("admin")){

                 dashboard HomePage = new dashboard();

                    if (frame != null) {
                        frame.setVisible(false);
                    } else if (FramePanel != null) {
                        FramePanel.setVisible(false);
                    }
                    HomePage.setVisible(true);
                }

                else{
                    // Show an error dialog if credentials don't match
                    JOptionPane.showMessageDialog(null, " Invalid Username or Password");
                }
            }

        });

        // Open the CreateAccount form when create account button is pressed
        createAccountButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                    CreateAccount createAccount = new CreateAccount();

                    if (frame != null) {
                        frame.setVisible(false);
                    }
                    else if (FramePanel != null) {
                        FramePanel.setVisible(false);
                    }
                    createAccount.setVisible(true);
            }
        });

    }

    public static void main() {
        Login loginForm = new Login();
        JFrame frame = new JFrame("GYM MANAGEMENT SYSTEM");
        frame.setContentPane(loginForm.FramePanel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setLocationRelativeTo(null);
        loginForm.frame = frame;
        frame.setVisible(true);
        frame.setResizable(false);
    }
}
