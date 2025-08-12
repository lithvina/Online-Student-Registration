<%@ page contentType="text/html;charset=UTF-8" %>
<html>
<head><title>Login</title></head>
<body>
<h2>Login</h2>
<form method="post" action="login">
  Email: <input name="email" type="email" required /><br/>
  Password: <input name="password" type="password" required /><br/>
  <button type="submit">Login</button>
</form>
<a href="register.jsp">Register</a>
<% if(request.getParameter("msg")!=null){ %>
  <p>Registered successfully. Please login.</p>
<% } %>
</body>
</html>
