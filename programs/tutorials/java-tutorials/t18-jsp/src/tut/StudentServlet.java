package tut;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

// MVC controller: gets data from the DAO, forwards to a JSP view
@WebServlet("/students")
public class StudentServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final transient StudentDao dao = new StudentDao();  // DAO is not Serializable

    @Override   // GET: show the list
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        try {
            req.setAttribute("students", dao.findAll());                       // model
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
        req.getRequestDispatcher("/WEB-INF/views/students.jsp").forward(req, res);  // view
    }

    @Override   // POST: add a student, then redirect (Post/Redirect/Get)
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        try {
            dao.add(req.getParameter("name"), req.getParameter("program"),
                    Integer.parseInt(req.getParameter("marks")));
        } catch (NumberFormatException e) {
            res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Marks must be a number");
            return;
        } catch (SQLException e) {
            throw new ServletException("Database error", e);
        }
        res.sendRedirect("students");
    }
}
