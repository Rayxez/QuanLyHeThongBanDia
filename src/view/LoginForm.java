/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author HOAI NAM
 */
import javax.swing.*;
import java.awt.*;

public class LoginForm extends JFrame {

    public LoginForm() {
        setTitle("Login Form");
        setSize(700, 400);
        setLocationRelativeTo(null); // Center the window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(false); // true nếu bạn muốn bỏ viền cửa sổ

        // Tổng panel chứa hai bên
        JPanel mainPanel = new JPanel(new GridLayout(1, 2));

        // Bên trái (Login text + icon)
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(255, 153, 51)); // Màu cam
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(BorderFactory.createEmptyBorder(60, 20, 60, 20));

        // Icon người dùng (bạn cần có file icon user_icon.png)
        JLabel iconLabel = new JLabel();
        ImageIcon icon = new ImageIcon("user_icon.png");
        Image scaledIcon = icon.getImage().getScaledInstance(100, 100, Image.SCALE_SMOOTH);
        iconLabel.setIcon(new ImageIcon(scaledIcon));
        iconLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel loginLabel = new JLabel("Login");
        loginLabel.setFont(new Font("Arial", Font.BOLD, 32));
        loginLabel.setForeground(Color.WHITE);
        loginLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(iconLabel);
        leftPanel.add(Box.createRigidArea(new Dimension(0, 20)));
        leftPanel.add(loginLabel);

        // Bên phải (form nhập)
        JPanel rightPanel = new JPanel();
        rightPanel.setBackground(new Color(10, 25, 47)); // Xanh đậm
        rightPanel.setLayout(null); // Sử dụng layout tự do

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setForeground(Color.WHITE);
        usernameLabel.setBounds(80, 50, 100, 25);

        JTextField usernameField = new JTextField();
        usernameField.setBounds(80, 80, 250, 30);
        usernameField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.WHITE));
        usernameField.setBackground(new Color(10, 25, 47));
        usernameField.setForeground(Color.WHITE);
        usernameField.setCaretColor(Color.WHITE);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setForeground(Color.WHITE);
        passwordLabel.setBounds(80, 130, 100, 25);

        JPasswordField passwordField = new JPasswordField();
        passwordField.setBounds(80, 160, 250, 30);
        passwordField.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, Color.WHITE));
        passwordField.setBackground(new Color(10, 25, 47));
        passwordField.setForeground(Color.WHITE);
        passwordField.setCaretColor(Color.WHITE);

        JButton loginButton = new JButton("Login");
        loginButton.setBounds(80, 210, 250, 40);
        loginButton.setBackground(new Color(255, 153, 51));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));

        JLabel signupLabel = new JLabel("Don't have Account");
        signupLabel.setBounds(80, 260, 250, 30);
        signupLabel.setForeground(Color.WHITE);
        signupLabel.setFont(new Font("Arial", Font.PLAIN, 12));

        // Add tất cả vào panel bên phải
        rightPanel.add(usernameLabel);
        rightPanel.add(usernameField);
        rightPanel.add(passwordLabel);
        rightPanel.add(passwordField);
        rightPanel.add(loginButton);
        rightPanel.add(signupLabel);

        // Thêm vào main panel
        mainPanel.add(leftPanel);
        mainPanel.add(rightPanel);

        add(mainPanel);
        setVisible(true);
    }

    public static void main(String[] args) {
        new LoginForm();
    }
}

