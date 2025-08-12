<%@ page import="java.util.List" %>
<%@ page import="com.example.reg.model.Course" %>
<%
  List<Course> courses = (List<Course>) request.getAttribute("courses");
%>
<html>
<head><title>Available Courses</title></head>
<body>
<h2>Available Courses</h2>

<% if (courses == null || courses.isEmpty()) { %>
  <p>No courses available at the moment.</p>
<% } else { %>
  <form method="post" action="registerCourse">
    <table border="1">
      <tr>
        <th>Code</th>
        <th>Title</th>
        <th>Instructor</th>
        <th>Schedule</th>
        <th>Action</th>
      </tr>
      <% for (Course c : courses) { %>
        <tr>
          <td><%= c.getCode() %></td>
          <td><%= c.getTitle() %></td>
          <td><%= c.getInstructor() %></td>
          <td><%= c.getSchedule() %></td>
          <td>
            <button name="courseId" value="<%= c.getCourseId() %>" type="submit">Register</button>
          </td>
        </tr>
      <% } %>
    </table>
  </form>
<% } %>

<a href="schedule">View My Schedule</a> | <a href="logout">Logout</a>
</body>
</html>
