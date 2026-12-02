<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List, notice.Notice, notice.Html" %>
<%
    @SuppressWarnings("unchecked")
    List<Notice> notices = (List<Notice>) request.getAttribute("notices");
    boolean teacher = "TEACHER".equals(session.getAttribute("role"));
%>
<!DOCTYPE html>
<html>
<head>
  <title>Notice Board</title>
  <style>
    body { font-family: sans-serif; background: #F4F6FA; margin: 20px; }
    .bar { background: #1B2A4A; color: #fff; padding: 10px 14px; }
    .bar a { color: #F2B8AE; float: right; }
    .notice { background: #fff; border-left: 4px solid #1F6F78; padding: 8px 12px; margin: 10px 0; }
    .meta { color: #777; font-size: 12px; }
    form.inline { display: inline; }
    input, textarea { width: 100%; box-sizing: border-box; margin: 4px 0; }
  </style>
</head>
<body>
  <div class="bar">Logged in as <b>${sessionScope.user}</b> (${sessionScope.role})
    <a href="logout">Logout</a></div>

  <% if (teacher) { %>
    <h3>Post a notice</h3>
    <form method="post" action="notices">
      <input type="hidden" name="action" value="add">
      <input name="title" placeholder="Title" maxlength="100" required>
      <textarea name="body" rows="2" placeholder="Details"></textarea>
      <button>Post</button>
    </form>
  <% } %>

  <h3>Notices (<%= notices.size() %>)</h3>
  <% for (Notice n : notices) { %>
    <div class="notice">
      <b><%= Html.esc(n.getTitle()) %></b>
      <% if (teacher) { %>
        <form class="inline" method="post" action="notices">
          <input type="hidden" name="action" value="delete">
          <input type="hidden" name="id" value="<%= n.getId() %>">
          <button>Delete</button>
        </form>
      <% } %>
      <div><%= Html.esc(n.getBody()) %></div>
      <div class="meta">by <%= Html.esc(n.getAuthor()) %> on <%= n.getPosted() %></div>
    </div>
  <% } %>
</body>
</html>
