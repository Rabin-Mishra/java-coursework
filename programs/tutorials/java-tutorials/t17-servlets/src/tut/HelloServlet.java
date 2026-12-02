package tut;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalTime;
import java.util.concurrent.atomic.AtomicInteger;

// URL: http://localhost:8080/t17/hello
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;          // servlets are Serializable
    private final AtomicInteger visits = new AtomicInteger();   // thread-safe counter

    @Override
    public void init() {
        System.out.println("init(): HelloServlet created");      // ONCE
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        System.out.println("doGet(): request " + visits.incrementAndGet());   // EVERY request
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println("<h1>Hello from a Servlet</h1>");
        out.println("<p>Server time: " + LocalTime.now().withNano(0) + "</p>");
        out.println("<p>Requests so far: " + visits.get() + "</p>");
        out.println("<p>Your browser: " + escape(req.getHeader("User-Agent")) + "</p>");
    }

    @Override
    public void destroy() {
        System.out.println("destroy(): HelloServlet removed");    // ONCE
    }

    static String escape(String s) {
        return s == null ? "" : s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }
}
