package studentresultsystem;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;
import java.sql.*;

public class ViewResult extends JFrame {
    
    JLabel lblTitle, lblRoll;
    JTextField txtRoll;
    JButton btnSearch, btnAll;
    JTable table;
    DefaultTableModel model;
    
    public ViewResult() {
        setTitle("View Result");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        
        lblTitle = new JLabel("VIEW RESULT");
        lblTitle.setBounds(280, 15, 200, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle);
        
        lblRoll = new JLabel("Roll Number:");
        lblRoll.setBounds(30, 60, 100, 25);
        add(lblRoll);
        
        txtRoll = new JTextField();
        txtRoll.setBounds(140, 60, 180, 25);
        add(txtRoll);
        
        btnSearch = new JButton("SEARCH");
        btnSearch.setBounds(340, 60, 100, 25);
        add(btnSearch);
        
        btnAll = new JButton("SHOW ALL");
        btnAll.setBounds(450, 60, 110, 25);
        add(btnAll);
        
        String[] columns = {"Name", "Roll No", "Subject", "Marks", "Total", "Percentage", "Grade"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        
        JScrollPane sp = new JScrollPane(table);
        sp.setBounds(20, 100, 650, 300);
        add(sp);
        
        btnSearch.addActionListener(e -> loadResult(txtRoll.getText()));
        btnAll.addActionListener(e -> loadResult(null));
        
        loadResult(null);
    }
    
    void loadResult(String roll) {
        model.setRowCount(0);
        try {
            Connection con = DBConnection.getConnection();
            String sql;
            PreparedStatement ps;
            
            if(roll != null && !roll.isEmpty()) {
                sql = "SELECT s.student_name, s.roll_number, r.subject_name, r.marks_obtained, r.total_marks FROM students s JOIN results r ON s.student_id = r.student_id WHERE s.roll_number=?";
                ps = con.prepareStatement(sql);
                ps.setString(1, roll);
            } else {
                sql = "SELECT s.student_name, s.roll_number, r.subject_name, r.marks_obtained, r.total_marks FROM students s JOIN results r ON s.student_id = r.student_id";
                ps = con.prepareStatement(sql);
            }
            
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                String name = rs.getString("student_name");
                String rollNo = rs.getString("roll_number");
                String subject = rs.getString("subject_name");
                int marks = rs.getInt("marks_obtained");
                int total = rs.getInt("total_marks");
                double percent = (marks * 100.0) / total;
                String grade;
                if(percent >= 90) grade = "A+";
                else if(percent >= 80) grade = "A";
                else if(percent >= 70) grade = "B";
                else if(percent >= 60) grade = "C";
                else if(percent >= 50) grade = "D";
                else grade = "F";
                
                model.addRow(new Object[]{name, rollNo, subject, marks, total, 
                    String.format("%.2f%%", percent), grade});
            }
        } catch(Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}