package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

// PU exam version: life cycle + doGet + doPost in one servlet
@WebServlet("/sum")
public class SumServlet extends HttpServlet {

    @Override   // GET: show the form
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        res.setContentType("text/html");
        res.getWriter().println("<form method='post' action='sum'>"
            + "<input name='a' size='4'> + <input name='b' size='4'>"
            + " <button>Add</button></form>");
    }

    @Override   // POST: read the form data and reply
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws IOException {
        int a = Integer.parseInt(req.getParameter("a"));
        int b = Integer.parseInt(req.getParameter("b"));
        res.setContentType("text/html");
        res.getWriter().println("<h2>Sum = " + (a + b) + "</h2>");
    }

    @Override public void init()    { System.out.println("SumServlet: init called"); }
    @Override public void destroy() { System.out.println("SumServlet: destroy called"); }
}
