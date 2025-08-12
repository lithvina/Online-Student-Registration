package com.example.reg;

import com.example.reg.dao.CourseDAO;
import com.example.reg.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/courses")
public class CourseListServlet extends HttpServlet {
    private CourseDAO dao = new CourseDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Student s = (Student) req.getSession().getAttribute("student");
        if (s == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        try {
            req.setAttribute("courses", dao.getAllCourses());
            req.getRequestDispatcher("courses.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
