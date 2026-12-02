<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.time.LocalDate, java.time.LocalTime" %>
<%-- JSP comment: never sent to the browser --%>
<!DOCTYPE html>
<html>
<head><title>JSP Essentials</title></head>
<body>
  <h1>JSP Essentials</h1>

  <%-- 1. expression: prints a value --%>
  <p>Today is <%= LocalDate.now() %></p>

  <%-- 2. scriptlet: Java statements --%>
  <% int hour = LocalTime.now().getHour(); %>
  <p><%= hour < 12 ? "Good morning" : "Good afternoon" %>!</p>

  <%-- 3. a form handled by welcome.jsp --%>
  <form action="welcome.jsp" method="post">
    Name: <input name="name" required>
    <button>Send</button>
  </form>

  <p><a href="students">Student list from the database (MVC)</a></p>
</body>
</html>
