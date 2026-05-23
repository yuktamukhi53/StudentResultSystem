package studentresultsystem;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class LoginForm extends JFrame {
    
    JLabel lblTitle, lblUser, lblPass;
    JTextField txtUsername;
    JPasswordField txtPassword;
    JButton btnLogin;
    
    public LoginForm() {
        setTitle("Student Result System - Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        
        lblTitle = new JLabel("STUDENT RESULT SYSTEM");
        lblTitle.setBounds(80, 20, 300, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle);
        
        lblUser = new JLabel("Username:");
        lblUser.setBounds(50, 80, 100, 25);
        add(lblUser);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(160, 80, 180, 25);
        add(txtUsername);
        
        lblPass = new JLabel("Password:");
        lblPass.setBounds(50, 130, 100, 25);
        add(lblPass);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 130, 180, 25);
        add(txtPassword);
        
        btnLogin = new JButton("LOGIN");
        btnLogin.setBounds(150, 190, 100, 35);
        add(btnLogin);
        
        btnLogin.addActionListener(e -> {
            String user = txtUsername.getText();
            String pass = new String(txtPassword.getPassword());
            
            try {
                Connection con = DBConnection.getConnection();
                String sql = "SELECT * FROM users WHERE username=? AND password=?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, user);
                ps.setString(2, pass);
                ResultSet rs = ps.executeQuery();
                
                if(rs.next()) {
                    JOptionPane.showMessageDialog(this, "Login Successful!");
                    new Dashboard().setVisible(true);
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Invalid Username or Password!");
                }
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
        
        setVisible(true);
    }
    
    public static void main(String[] args) {
        new LoginForm();
    }
}