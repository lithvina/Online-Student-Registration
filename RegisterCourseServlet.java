package com.example.reg;

import com.example.reg.dao.RegistrationDAO;
import com.example.reg.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/registerCourse")
public class RegisterCourseServlet extends HttpServlet {
    private RegistrationDAO dao = new RegistrationDAO();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Student s = (Student) req.getSession().getAttribute("student");
        if (s == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        int courseId = Integer.parseInt(req.getParameter("courseId"));
        try {
            dao.registerCourse(s.getStudentId(), courseId);
            resp.sendRedirect("schedule");
        } catch (Exception e) {
            req.setAttribute("error", "Could not register: " + e.getMessage());
            req.getRequestDispatcher("courses.jsp").forward(req, resp);
        }
    }
}
