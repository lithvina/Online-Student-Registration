package com.example.reg.dao;

import com.example.reg.model.Course;
import com.example.reg.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CourseDAO {
    public List<Course> getAllCourses() throws SQLException {
        String sql = "SELECT * FROM courses";
        List<Course> list = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement p = c.prepareStatement(sql);
             ResultSet rs = p.executeQuery()) {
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
        return list;
    }
}
