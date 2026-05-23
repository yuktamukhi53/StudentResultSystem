package studentresultsystem;

import java.awt.*;
import javax.swing.*;
import java.sql.*;

public class ResultForm extends JFrame {
    
    JLabel lblTitle, lblRoll, lblSubject, lblMarks, lblTotal, lblExam, lblYear;
    JTextField txtRoll, txtSubject, txtMarks, txtTotal, txtExam, txtYear;
    JButton btnSave, btnClear;
    
    public ResultForm() {
        setTitle("Add Result");
        setSize(450, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(null);
        
        lblTitle = new JLabel("ADD RESULT");
        lblTitle.setBounds(160, 15, 200, 30);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 16));
        add(lblTitle);
        
        lblRoll = new JLabel("Roll Number:");
        lblRoll.setBounds(30, 65, 120, 25);
        add(lblRoll);
        txtRoll = new JTextField();
        txtRoll.setBounds(160, 65, 200, 25);
        add(txtRoll);
        
        lblSubject = new JLabel("Subject:");
        lblSubject.setBounds(30, 105, 120, 25);
        add(lblSubject);
        txtSubject = new JTextField();
        txtSubject.setBounds(160, 105, 200, 25);
        add(txtSubject);
        
        lblMarks = new JLabel("Marks Obtained:");
        lblMarks.setBounds(30, 145, 120, 25);
        add(lblMarks);
        txtMarks = new JTextField();
        txtMarks.setBounds(160, 145, 200, 25);
        add(txtMarks);
        
        lblTotal = new JLabel("Total Marks:");
        lblTotal.setBounds(30, 185, 120, 25);
        add(lblTotal);
        txtTotal = new JTextField();
        txtTotal.setBounds(160, 185, 200, 25);
        add(txtTotal);
        
        lblExam = new JLabel("Exam Type:");
        lblExam.setBounds(30, 225, 120, 25);
        add(lblExam);
        txtExam = new JTextField();
        txtExam.setBounds(160, 225, 200, 25);
        add(txtExam);
        
        lblYear = new JLabel("Exam Year:");
        lblYear.setBounds(30, 265, 120, 25);
        add(lblYear);
        txtYear = new JTextField();
        txtYear.setBounds(160, 265, 200, 25);
        add(txtYear);
        
        btnSave = new JButton("SAVE");
        btnSave.setBounds(100, 330, 100, 35);
        add(btnSave);
        
        btnClear = new JButton("CLEAR");
        btnClear.setBounds(230, 330, 100, 35);
        add(btnClear);
        
        btnSave.addActionListener(e -> {
            try {
                Connection con = DBConnection.getConnection();
                String findStudent = "SELECT student_id FROM students WHERE roll_number=?";
                PreparedStatement ps1 = con.prepareStatement(findStudent);
                ps1.setString(1, txtRoll.getText());
                ResultSet rs = ps1.executeQuery();
                
                if(rs.next()) {
                    int studentId = rs.getInt("student_id");
                    String sql = "INSERT INTO results (student_id, subject_name, marks_obtained, total_marks, exam_type, exam_year) VALUES (?,?,?,?,?,?)";
                    PreparedStatement ps = con.prepareStatement(sql);
                    ps.setInt(1, studentId);
                    ps.setString(2, txtSubject.getText());
                    ps.setInt(3, Integer.parseInt(txtMarks.getText()));
                    ps.setInt(4, Integer.parseInt(txtTotal.getText()));
                    ps.setString(5, txtExam.getText());
                    ps.setInt(6, Integer.parseInt(txtYear.getText()));
                    ps.executeUpdate();
                    JOptionPane.showMessageDialog(this, "Result Saved Successfully!");
                    clearFields();
                } else {
                    JOptionPane.showMessageDialog(this, "Student Not Found!");
                }
            } catch(Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });
        
        btnClear.addActionListener(e -> clearFields());
    }
    
    void clearFields() {
        txtRoll.setText("");
        txtSubject.setText("");
        txtMarks.setText("");
        txtTotal.setText("");
        txtExam.setText("");
        txtYear.setText("");
    }
}