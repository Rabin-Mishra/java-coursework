package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/calc")
public class CalcServlet extends HttpServlet {

    @Override  // GET /calc -> form;  GET /calc?a=5&b=7 -> add
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        if (req.getParameter("a") == null) showForm(res);
        else add(req, res);
    }

    @Override  // POST /calc with body a=5&b=7 -> add
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        add(req, res);
    }

    private void showForm(HttpServletResponse res)
            throws IOException {
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println(Html.page("Calculator",
              "<form method='post' action='calc'>"
            + "<input name='a' size='4'> + "
            + "<input name='b' size='4'> <button>Add</button>"
            + "</form>"));
    }

    private void add(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        String body;
        try {
            int a = Integer.parseInt(req.getParameter("a"));
            int b = Integer.parseInt(req.getParameter("b"));
            body = a + " + " + b + " = " + (a + b);
        } catch (NumberFormatException e) {
            res.setStatus(400);
            body = "Please enter two whole numbers.";
        }
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println(Html.page(req.getMethod()
            + " result", "<p>" + body + "</p>"
            + "<a href='calc'>Again</a>"));
    }
}
