<%@ page import="java.util.List" %>
<%@ page import="com.example.reg.model.Course" %>
<%
  List<Course> myCourses = (List<Course>) request.getAttribute("myCourses");
%>
<html>
<head><title>My Schedule</title></head>
<body>
<h2>My Registered Courses</h2>

<% if (myCourses == null || myCourses.isEmpty()) { %>
  <p>You have not registered for any courses yet.</p>
<% } else { %>
  <table border="1">
    <tr>
      <th>Code</th>
      <th>Title</th>
      <th>Schedule</th>
    </tr>
    <% for (Course c : myCourses) { %>
      <tr>
        <td><%= c.getCode() %></td>
        <td><%= c.getTitle() %></td>
        <td><%= c.getSchedule() %></td>
      </tr>
    <% } %>
  </table>
<% } %>

<a href="courses">Back to Courses</a>
</body>
</html>
