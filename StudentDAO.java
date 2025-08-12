package com.example.reg.dao;

import com.example.reg.model.Student;
import com.example.reg.util.DBConnection;

import java.sql.*;

public class StudentDAO {
    public boolean createStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (name,email,password) VALUES (?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, s.getName());
            p.setString(2, s.getEmail());
            p.setString(3, s.getPassword());
            return p.executeUpdate() == 1;
        }
    }

    public Student findByEmailAndPassword(String email, String password) throws SQLException {
        String sql = "SELECT * FROM students WHERE email = ? AND password = ?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setString(1, email);
            p.setString(2, password);
            try (ResultSet rs = p.executeQuery()) {
                if (rs.next()) {
                    Student s = new Student();
                    s.setStudentId(rs.getInt("student_id"));
                    s.setName(rs.getString("name"));
                    s.setEmail(rs.getString("email"));
                    s.setPassword(rs.getString("password"));
                    return s;
                }
                return null;
            }
        }
    }
}
