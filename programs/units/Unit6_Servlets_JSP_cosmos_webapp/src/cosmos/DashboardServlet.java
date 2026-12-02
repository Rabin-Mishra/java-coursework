package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.Date;

// Only for logged-in users (checks the session)
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        HttpSession s = req.getSession(false);          // don't create
        if (s == null || s.getAttribute("user") == null) {
            res.sendRedirect("login");                  // not logged in
            return;
        }
        Integer views = (Integer) s.getAttribute("views");
        views = (views == null) ? 1 : views + 1;
        s.setAttribute("views", views);

        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println(Html.page("Dashboard",
              "<p>Hello, <b>" + Html.esc(s.getAttribute("user"))
            + "</b></p><p>Session created: "
            + new Date(s.getCreationTime())
            + "<br>Pages viewed this session: " + views + "</p>"
            + "<a href='students'>Students</a> | "
            + "<a href='logout'>Logout</a>"));
    }
}
