<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="tut.Html" %>
<% request.setCharacterEncoding("UTF-8"); %>
<!DOCTYPE html>
<html>
<body>
  <%-- read form data with the implicit 'request' object --%>
  <h2>Welcome, <%= Html.esc(request.getParameter("name")) %>!</h2>
  <p>The form was sent with <%= request.getMethod() %>.</p>
  <p>Your session id: <%= session.getId() %></p>
  <a href="index.jsp">Back</a>
</body>
</html>
