package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

// Different kinds of HTTP responses: /status?code=...
@WebServlet("/status")
public class StatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        String code = req.getParameter("code");
        if ("404".equals(code)) {
            res.sendError(404, "No such student");      // error page
        } else if ("302".equals(code)) {
            res.sendRedirect("hello");                  // go elsewhere
        } else if ("201".equals(code)) {
            res.setStatus(HttpServletResponse.SC_CREATED);
            res.setHeader("Location", "/cosmos/students");
            res.getWriter().println("Created");
        } else {                                        // 200 OK
            res.setContentType("application/json");
            res.getWriter().println("{\"status\": \"OK\"}");
        }
    }
}
