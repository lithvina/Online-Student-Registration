package com.example.reg;

import com.example.reg.dao.RegistrationDAO;
import com.example.reg.model.Student;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/schedule")
public class ScheduleServlet extends HttpServlet {
    private RegistrationDAO dao = new RegistrationDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Student s = (Student) req.getSession().getAttribute("student");
        if (s == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        try {
            req.setAttribute("myCourses", dao.getRegisteredCourses(s.getStudentId()));
            req.getRequestDispatcher("schedule.jsp").forward(req, resp);
        } catch (Exception e) {
            throw new ServletException(e);
        }
    }
}
