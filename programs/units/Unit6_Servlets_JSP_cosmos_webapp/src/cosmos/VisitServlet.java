package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

// Counts visits with a cookie stored in the browser
@WebServlet("/visit")
public class VisitServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        int visits = 0;
        Cookie[] cookies = req.getCookies();         // may be null
        if (cookies != null)
            for (Cookie c : cookies)
                if (c.getName().equals("visits"))
                    visits = toInt(c.getValue());
        visits++;

        Cookie c = new Cookie("visits", String.valueOf(visits));
        c.setMaxAge(30 * 24 * 60 * 60);             // keep for 30 days
        c.setHttpOnly(true);                        // hidden from JavaScript
        res.addCookie(c);                           // -> Set-Cookie header

        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println(Html.page("Cookie demo",
            visits == 1 ? "<p>Welcome, first-time visitor!</p>"
                        : "<p>Welcome back! Visit number <b>"
                          + visits + "</b></p>"));
    }

    private static int toInt(String s) {           // cookie may be edited
        try { return Integer.parseInt(s); }
        catch (NumberFormatException e) { return 0; }
    }
}
