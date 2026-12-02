package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

// PU program: sessions AND cookies on one page
@WebServlet("/track")
public class TrackServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        // ---- session: data kept on the server ----
        HttpSession session = req.getSession();
        Integer s = (Integer) session.getAttribute("count");
        s = (s == null) ? 1 : s + 1;
        session.setAttribute("count", s);

        // ---- cookie: data kept in the browser ----
        int c = 0;
        if (req.getCookies() != null)
            for (Cookie k : req.getCookies())
                if (k.getName().equals("count")) c = Integer.parseInt(k.getValue());
        c++;
        Cookie cookie = new Cookie("count", String.valueOf(c));
        cookie.setMaxAge(24 * 60 * 60);               // one day
        res.addCookie(cookie);

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();
        out.println("<h2>Session id: " + session.getId() + "</h2>");
        out.println("<p>New session? " + session.isNew() + "</p>");
        out.println("<p>Visits in this session : " + s + "</p>");
        out.println("<p>Visits stored in cookie: " + c + "</p>");
    }
}
