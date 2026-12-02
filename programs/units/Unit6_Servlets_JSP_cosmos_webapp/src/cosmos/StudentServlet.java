package cosmos;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.*;

@WebServlet("/students")
public class StudentServlet extends HttpServlet {

    @Override   // GET: list all students + an "add" form
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        StringBuilder html = new StringBuilder("<table><tr>"
            + "<th>ID</th><th>Name</th><th>Program</th>"
            + "<th>Marks</th></tr>");
        String sql = "SELECT id, name, program, marks"
                   + " FROM student ORDER BY id";
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next())
                html.append("<tr>").append(td(rs.getInt(1)))
                    .append(td(rs.getString(2)))
                    .append(td(rs.getString(3)))
                    .append(td(rs.getInt(4))).append("</tr>");
        } catch (SQLException e) {
            throw new IOException("Database error", e);     // -> 500
        }
        html.append("</table><h2>Add student</h2>"
            + "<form method='post' action='students'>"
            + "<input name='name' placeholder='Name' required> "
            + "<input name='program' placeholder='Program'> "
            + "<input name='marks' type='number' min='0' placeholder='Marks'> "
            + "<button>Save</button></form>");
        res.setContentType("text/html;charset=UTF-8");
        res.getWriter().println(Html.page("Students", html.toString()));
    }

    @Override   // POST: insert, then redirect (Post/Redirect/Get)
    protected void doPost(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        req.setCharacterEncoding("UTF-8");
        String sql = "INSERT INTO student(name, program, marks)"
                   + " VALUES (?, ?, ?)";
        try (Connection con = DB.connect();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, req.getParameter("name"));
            ps.setString(2, req.getParameter("program"));
            ps.setInt(3, Integer.parseInt(req.getParameter("marks")));
            ps.executeUpdate();
        } catch (SQLException | NumberFormatException e) {
            res.sendError(400, "Could not save the student");
            return;
        }
        res.sendRedirect("students");          // browser GETs the list
    }

    private static String td(Object v) {
        return "<td>" + Html.esc(v) + "</td>";
    }
}
