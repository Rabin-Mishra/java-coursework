<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.time.LocalDate" %>
<%-- JSP comment: never sent to the browser --%>
<%! private int visits = 0; %>
<html>
<head><link rel="stylesheet" href="style.css"></head>
<body>
  <h1>Hello from JSP</h1>
  <% visits++; %>
  <p>Today is <%= LocalDate.now() %></p>
  <p>This page was viewed <%= visits %> time(s).</p>
  <p>Your IP: ${pageContext.request.remoteAddr}</p>
  <ul>
  <% for (int i = 1; i <= 3; i++) { %>
    <li>Item <%= i %></li>
  <% } %>
  </ul>
</body>
</html>
