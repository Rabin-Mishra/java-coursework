package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;
import java.time.LocalTime;

// URL: http://localhost:8080/cosmos/hello
@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
            throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        out.println("<html><body>");
        out.println("<h1>Hello from a Servlet!</h1>");
        out.println("<p>Server time: "
                    + LocalTime.now().withNano(0) + "</p>");
        out.println("</body></html>");
    }
}
