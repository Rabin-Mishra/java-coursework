<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, tut.Student, tut.Html" %>
<%
    @SuppressWarnings("unchecked")
    List<Student> students = (List<Student>) request.getAttribute("students");
%>
<!DOCTYPE html>
<html>
<head><title>Students</title></head>
<body>
  <h2>Students (<%= students.size() %>)</h2>
  <table border="1" cellpadding="6">
    <tr><th>ID</th><th>Name</th><th>Program</th><th>Marks</th></tr>
    <% for (Student s : students) { %>
      <tr>
        <td><%= s.getId() %></td>
        <td><%= Html.esc(s.getName()) %></td>
        <td><%= Html.esc(s.getProgram()) %></td>
        <td><%= s.getMarks() %></td>
      </tr>
    <% } %>
  </table>

  <h3>Add student</h3>
  <form method="post" action="students">
    <input name="name" placeholder="Name" required>
    <input name="program" placeholder="Program">
    <input name="marks" type="number" min="0" max="100" required>
    <button>Save</button>
  </form>
  <p><a href="index.jsp">Home</a></p>
</body>
</html>
