/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package loginandregister;

import javax.swing.*;
import java.awt.*;

public class LoginAndRegister {
    private static JFrame frame;
    private static JPanel loginPanel, registerPanel, homePanel;  

    private static JTextField loginUsernameField;
    private static JPasswordField loginPasswordField;

    private static JTextField regFirstNameField;
    private static JTextField regLastNameField;
    private static JTextField regPhoneField;
    private static JTextField regUsernameField;
    private static JPasswordField regPasswordField;
    private static JPasswordField regConfirmPasswordField;

    private static String storedUsername;
    private static String storedPassword;
    private static String storedFirstName;
    private static String storedLastName;                                                
    private static String storedPhone;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            frame = new JFrame("Login & Registration");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLocationRelativeTo(null);

            showLoginPanel();

            frame.setVisible(true);
        });
    }

    // ================== LOGIN PANEL ==================
    private static void showLoginPanel() {
        loginPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        frame.setContentPane(loginPanel);

        loginUsernameField = new JTextField();
        loginPasswordField = new JPasswordField();

        JButton loginBtn = new JButton("Login");
        JButton toRegisterBtn = new JButton("Register");

        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(loginUsernameField);
        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(loginPasswordField);
        loginPanel.add(loginBtn);
        loginPanel.add(toRegisterBtn);

        loginBtn.addActionListener(e -> {
            String enteredUsername = loginUsernameField.getText();
            String enteredPassword = new String(loginPasswordField.getPassword());

            if (loginUser(enteredUsername, enteredPassword)) {
                showHomePage();
            } else {
                JOptionPane.showMessageDialog(frame, "Invalid login. Please try again.");
            }
        });

        toRegisterBtn.addActionListener(e -> showRegisterPanel());

        frame.revalidate();
        frame.repaint();
    }

    // ================== REGISTER PANEL ==================
    private static void showRegisterPanel() {
        registerPanel = new JPanel(new GridLayout(7, 2, 10, 10));
        frame.setContentPane(registerPanel);

        regFirstNameField = new JTextField();
        regLastNameField = new JTextField();
        regPhoneField = new JTextField();
        regUsernameField = new JTextField();
        regPasswordField = new JPasswordField();
        regConfirmPasswordField = new JPasswordField();

        JButton registerBtn = new JButton("Register");
        JButton backBtn = new JButton("Back to Login");

        registerPanel.add(new JLabel("First Name:"));
        registerPanel.add(regFirstNameField);
        registerPanel.add(new JLabel("Last Name:"));
        registerPanel.add(regLastNameField);
        registerPanel.add(new JLabel("Phone Number (+countrycode):"));
        registerPanel.add(regPhoneField);
        registerPanel.add(new JLabel("Username:"));
        registerPanel.add(regUsernameField);
        registerPanel.add(new JLabel("Password:"));
        registerPanel.add(regPasswordField);
        registerPanel.add(new JLabel("Confirm Password:"));
        registerPanel.add(regConfirmPasswordField);

        registerPanel.add(registerBtn);
        registerPanel.add(backBtn);

        registerBtn.addActionListener(e -> {
            String firstName = regFirstNameField.getText();
            String lastName = regLastNameField.getText();
            String phone = regPhoneField.getText();
            String username = regUsernameField.getText();
            String password = new String(regPasswordField.getPassword());
            String confirmPassword = new String(regConfirmPasswordField.getPassword());

            String result = registerUser(firstName, lastName, phone, username, password, confirmPassword);
            JOptionPane.showMessageDialog(frame, result);

            if (result.equals("User registered successfully!")) {
                showLoginPanel();
            }
        });

        backBtn.addActionListener(e -> showLoginPanel());

        frame.revalidate();
        frame.repaint();
    }

    // ================== HOME PAGE ==================
    private static void showHomePage() {
        homePanel = new JPanel();
        frame.setContentPane(homePanel);

        JLabel welcome = new JLabel("Welcome, " + storedFirstName + " " + storedLastName + "!");
        homePanel.add(welcome);

        JButton logoutBtn = new JButton("Logout");
        homePanel.add(logoutBtn);

        logoutBtn.addActionListener(e -> showLoginPanel());

        frame.revalidate();
        frame.repaint();
    }

    // ================== USER LOGIC ==================
    private static String registerUser(String firstName, String lastName, String phone,
                                       String username, String password, String confirmPassword) {
        if (firstName.isEmpty() || lastName.isEmpty() || phone.isEmpty() ||
                username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            return "All fields are required!";
        }

        if (!password.equals(confirmPassword)) {
            return "Passwords do not match!";
        }

        if (username.length() > 5 || !username.contains("_")) {
            return "Username must contain '_' and be at most 5 characters long!";
        }

        if (password.length() < 8 ||
                !password.matches(".*[A-Z].*") ||
                !password.matches(".*\\d.*") ||
                !password.matches(".*[@#$%^&+=!].*")) {
            return "Password must be 8+ chars, include uppercase, number, and special char!";
        }

        if (!phone.startsWith("+27") || !phone.matches("\\+27\\d{9}")) {
            return "Phone number must start with +27 and be followed by 9 digits!";
        }

        storedFirstName = firstName;
        storedLastName = lastName;
        storedPhone = phone;
        storedUsername = username;
        storedPassword = password;

        return "User registered successfully!";
    }

    private static boolean loginUser(String username, String password) {
        return username.equals(storedUsername) && password.equals(storedPassword);
    }
}
