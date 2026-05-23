package studentresultsystem;

import java.awt.*;
import javax.swing.*;

public class Dashboard extends JFrame {
    
    JButton btnAddStudent, btnViewResult, btnAddResult, btnExit;
    JLabel lblTitle;
    
    public Dashboard() {
        setTitle("Student Result System - Dashboard");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);
        
        lblTitle = new JLabel("STUDENT RESULT SYSTEM");
        lblTitle.setBounds(120, 20, 300, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 18));
        add(lblTitle);
        
        btnAddStudent = new JButton("Add Student");
        btnAddStudent.setBounds(150, 100, 180, 40);
        add(btnAddStudent);
        
        btnAddResult = new JButton("Add Result");
        btnAddResult.setBounds(150, 160, 180, 40);
        add(btnAddResult);
        
        btnViewResult = new JButton("View Result");
        btnViewResult.setBounds(150, 220, 180, 40);
        add(btnViewResult);
        
        btnExit = new JButton("Exit");
        btnExit.setBounds(150, 290, 180, 40);
        add(btnExit);
        
        btnAddStudent.addActionListener(e -> {
            new StudentForm().setVisible(true);
        });
        
        btnAddResult.addActionListener(e -> {
            new ResultForm().setVisible(true);
        });
        
        btnViewResult.addActionListener(e -> {
            new ViewResult().setVisible(true);
        });
        
        btnExit.addActionListener(e -> {
            System.exit(0);
        });
    }
    
    public static void main(String[] args) {
        new Dashboard().setVisible(true);
    }
}