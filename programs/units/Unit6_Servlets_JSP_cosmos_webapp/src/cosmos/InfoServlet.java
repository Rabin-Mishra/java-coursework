package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.util.Collections;

// Shows what is inside an HTTP request
@WebServlet("/info")
public class InfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        res.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println("Method      : " + req.getMethod());
        out.println("URI         : " + req.getRequestURI());
        out.println("Context path: " + req.getContextPath());
        out.println("Servlet path: " + req.getServletPath());
        out.println("Query string: " + req.getQueryString());
        out.println("Param x     : " + req.getParameter("x"));
        out.println("Client IP   : " + req.getRemoteAddr());
        out.println("Protocol    : " + req.getProtocol());
        out.println("--- headers ---");
        for (String h : Collections.list(req.getHeaderNames()))
            out.println(h + ": " + req.getHeader(h));
    }
}
