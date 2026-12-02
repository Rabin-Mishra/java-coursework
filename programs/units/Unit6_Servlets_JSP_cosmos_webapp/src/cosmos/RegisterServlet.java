package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.*;

// Receives register.html (POST)
@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        req.setCharacterEncoding("UTF-8");                // before reading!
        String name    = req.getParameter("name");        // text
        String email   = req.getParameter("email");       // email
        String program = req.getParameter("program");     // select
        String gender  = req.getParameter("gender");      // radio
        String[] skills = req.getParameterValues("skills"); // checkboxes

        res.setContentType("text/html;charset=UTF-8");
        PrintWriter out = res.getWriter();
        if (name == null || name.isBlank()) {             // validate
            res.setStatus(400);
            out.println(Html.page("Error",
                "<p class='err'>Name is required.</p>"));
            return;
        }
        String list = (skills == null) ? "none"
                                       : String.join(", ", skills);
        out.println(Html.page("Registered",
              "<p>Welcome, <b>" + Html.esc(name) + "</b></p>"
            + "<p>Email: "    + Html.esc(email)
            + "<br>Program: " + Html.esc(program)
            + "<br>Gender: "  + Html.esc(gender)
            + "<br>Skills: "  + Html.esc(list) + "</p>"));
    }
}
