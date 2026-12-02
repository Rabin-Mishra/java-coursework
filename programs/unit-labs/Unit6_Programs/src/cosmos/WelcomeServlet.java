package cosmos;

import jakarta.servlet.*;
import java.io.*;

// Mapped in web.xml (no annotation).
// GenericServlet: one protocol-independent service() method.
public class WelcomeServlet extends GenericServlet {

    @Override
    public void service(ServletRequest req, ServletResponse res)
            throws ServletException, IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println("<h2>Welcome! (mapped in web.xml)</h2>");
        out.println("<p>Server: "
            + getServletContext().getServerInfo() + "</p>");
    }
}
