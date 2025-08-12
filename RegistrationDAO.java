package com.example.reg.dao;

import com.example.reg.model.Course;
import com.example.reg.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistrationDAO {
    public boolean registerCourse(int studentId, int courseId) throws SQLException {
        String sql = "INSERT INTO registrations (student_id, course_id) VALUES (?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, studentId);
            p.setInt(2, courseId);
            return p.executeUpdate() == 1;
        }
    }

    public List<Course> getRegisteredCourses(int studentId) throws SQLException {
        String sql = "SELECT c.* FROM courses c " +
                     "JOIN registrations r ON c.course_id=r.course_id " +
                     "WHERE r.student_id=?";
        List<Course> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql)) {
            p.setInt(1, studentId);
            try (ResultSet rs = p.executeQuery()) {
                while (rs.next()) {
                    Course course = new Course();
                    course.setCourseId(rs.getInt("course_id"));
                    course.setCode(rs.getString("code"));
                    course.setTitle(rs.getString("title"));
                    course.setInstructor(rs.getString("instructor"));
                    course.setSchedule(rs.getString("schedule"));
                    list.add(course);
                }
            }
        }
        return list;
    }
}
