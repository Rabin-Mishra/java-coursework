package tut;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

// GET /result shows a form, POST /result processes it
@WebServlet("/result")
public class ResultServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;          // servlets are Serializable

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println("""
                <h2>Check Result</h2>
                <form method="post" action="result">
                  Name:  <input name="name" required><br><br>
                  Marks: <input name="marks" type="number" min="0" max="100" required><br><br>
                  <button>Check</button>
                </form>""");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String name = HelloServlet.escape(req.getParameter("name"));   // never trust input
        int marks;
        try {
            marks = Integer.parseInt(req.getParameter("marks"));
        } catch (NumberFormatException e) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Marks must be a number");
            return;
        }
        String result = marks >= 45 ? "PASS" : "FAIL";
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println("<h2>" + name + " scored " + marks + ": " + result + "</h2>"
                + "<a href=\"result\">Check another</a>");
    }
}
