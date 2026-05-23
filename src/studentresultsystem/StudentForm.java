package studentresultsystem;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class StudentForm extends JFrame {
    
    JLabel lblTitle, lblRoll, lblName, lblClass, lblSection, lblContact;
    JTextField txtRoll, txtName, txtClass, txtSection, txtContact;
    JButton btnSave, btnClear;
    
    public StudentForm() {
        setTitle("Add Student");
        setSize(450, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        
        lblTitle = new JLabel("ADD STUDENT");
        lblTitle.setBounds(160, 15, 200, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle);
        
        lblRoll = new JLabel("Roll Number:");
        lblRoll.setBounds(30, 65, 120, 25);
        add(lblRoll);
        txtRoll = new JTextField();
        txtRoll.setBounds(160, 65, 200, 25);
        add(txtRoll);
        
        lblName = new JLabel("Student Name:");
        lblName.setBounds(30, 105, 120, 25);
        add(lblName);
        txtName = new JTextField();
        txtName.setBounds(160, 105, 200, 25);
        add(txtName);
        
        lblClass = new JLabel("Class:");
        lblClass.setBounds(30, 145, 120, 25);
        add(lblClass);
        txtClass = new JTextField();
        txtClass.setBounds(160, 145, 200, 25);
        add(txtClass);
        
        lblSection = new JLabel("Section:");
        lblSection.setBounds(30, 185, 120, 25);
        add(lblSection);
        txtSection = new JTextField();
        txtSection.setBounds(160, 185, 200, 25);
        add(txtSection);
        
        lblContact = new JLabel("Contact:");
        lblContact.setBounds(30, 225, 120, 25);
        add(lblContact);
        txtContact = new JTextField();
        txtContact.setBounds(160, 225, 200, 25);
        add(txtContact);
        
        btnSave = new JButton("SAVE");
        btnSave.setBounds(100, 290, 100, 35);
        add(btnSave);
        
        btnClear = new JButton("CLEAR");
        btnClear.setBounds(230, 290, 100, 35);
        add(btnClear);
        
        btnSave.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                String sql = "INSERT INTO students (roll_number, student_name, class_name, section, contact) VALUES (?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, txtRoll.getText());
                ps.setString(2, txtName.getText());
                ps.setString(3, txtClass.getText());
                ps.setString(4, txtSection.getText());
                ps.setString(5, txtContact.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Student Saved Successfully!");
                clearFields();
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
        
        btnClear.addActionListener(e -> clearFields());
    }
    
    void clearFields() {
        txtRoll.setText("");
        txtName.setText("");
        txtClass.setText("");
        txtSection.setText("");
        txtContact.setText("");
    }
}
