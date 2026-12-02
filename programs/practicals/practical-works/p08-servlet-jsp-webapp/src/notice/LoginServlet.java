package notice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.Map;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    // demo accounts: user -> {password, role}. Real apps keep HASHED passwords in a database.
    private static final Map<String, String[]> USERS = Map.of(
            "teacher", new String[] {"java123", "TEACHER"},
            "student", new String[] {"cosmos", "STUDENT"});

    @Override   // show the login form
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, res);
    }

    @Override   // check the form
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        String user = req.getParameter("username");
        String pass = req.getParameter("password");
        String[] account = user == null ? null : USERS.get(user.trim().toLowerCase());

        if (account == null || !account[0].equals(pass)) {
            req.setAttribute("error", "Wrong username or password");
            req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, res);
            return;
        }
        req.getSession();                       // make sure a session exists ...
        // ... and give it a new id (prevents session fixation)
        req.changeSessionId();
        HttpSession session = req.getSession();
        session.setAttribute("user", user.trim().toLowerCase());
        session.setAttribute("role", account[1]);

        // remembered for 7 days
        Cookie remember = new Cookie("lastUser", user.trim().toLowerCase());
        remember.setMaxAge(7 * 24 * 60 * 60);
        remember.setHttpOnly(true);
        res.addCookie(remember);
        res.sendRedirect("notices");
    }
}
