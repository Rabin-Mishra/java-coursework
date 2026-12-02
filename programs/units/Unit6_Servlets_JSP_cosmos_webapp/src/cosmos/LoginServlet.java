package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

// Session + cookie demo:  GET = form,  POST = check login
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override   // show the form, pre-filled from a cookie
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        String last = "";
        if (req.getCookies() != null)
            for (Cookie c : req.getCookies())
                if (c.getName().equals("lastUser")) last = c.getValue();
        String err = req.getParameter("error") == null ? ""
            : "<p class='err'>Wrong username or password</p>";
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println(Html.page("Login", err
            + "<form method='post' action='login'>"
            + "<input name='username' placeholder='username' value='" + Html.esc(last) + "'> "
            + "<input name='password' type='password' placeholder='password'> "
            + "<label><input type='checkbox' name='remember'>"
            + " Remember me</label> <button>Login</button></form>"));
    }

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        if (!"admin".equals(user) || !"secret".equals(pass)) {
            res.sendRedirect("login?error=1");          // lab-only check
            return;
        }
        HttpSession old = req.getSession(false);
        if (old != null) old.invalidate();              // new session id
        HttpSession s = req.getSession();               // create session
        s.setAttribute("user", user);                   // store data

        if (req.getParameter("remember") != null) {
            Cookie c = new Cookie("lastUser", user);
            c.setMaxAge(7 * 24 * 60 * 60);              // one week
            res.addCookie(c);
        }
        res.sendRedirect("dashboard");
    }
}
