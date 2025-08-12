<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Register</title></head>
<body>
<h2>Student Registration</h2>
<form method="post" action="register">
  Name: <input name="name" required /><br/>
  Email: <input name="email" type="email" required /><br/>
  Password: <input name="password" type="password" required /><br/>
  <button type="submit">Register</button>
</form>
<a href="login.jsp">Already have an account? Login</a>
</body>
</html>
