<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Login - Notice Board</title>
  <style>
    body { font-family: sans-serif; background: #F4F6FA; }
    .card { width: 300px; margin: 40px auto; padding: 20px; background: #fff;
            border-top: 4px solid #C0392B; }
    input { width: 100%; padding: 6px; margin: 4px 0 10px; box-sizing: border-box; }
    button { background: #1B2A4A; color: #fff; border: 0; padding: 8px 16px; }
    .error { color: #C0392B; }
  </style>
</head>
<body>
  <div class="card">
    <h2>Cosmos Notice Board</h2>
    <%-- EL: ${error} is empty when there is no error attribute --%>
    <p class="error">${error}</p>
    <form method="post" action="login">
      Username <input name="username" value="${cookie.lastUser.value}" required>
      Password <input name="password" type="password" required>
      <button>Login</button>
    </form>
    <p><small>Demo: teacher / java123 &nbsp; or &nbsp; student / cosmos</small></p>
  </div>
</body>
</html>
