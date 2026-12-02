package cosmos;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.time.LocalTime;

// MVC: servlet = Controller, request attributes = Model,
//      JSP = View
@WebServlet("/greet")
public class GreetServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res)
            throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name == null || name.isBlank()) name = "Guest";
        int h = LocalTime.now().getHour();
        String msg = h < 12 ? "Good morning"
                   : h < 17 ? "Good afternoon" : "Good evening";

        req.setAttribute("name", Html.esc(name));     // Model
        req.setAttribute("msg", msg);
        req.getRequestDispatcher("/WEB-INF/views/greet.jsp")
           .forward(req, res);                         // View
    }
}
