package notice;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

// CONTROLLER: reads the request, uses the model (NoticeStore), chooses the view (JSP)
@WebServlet("/notices")
public class NoticeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    @Override   // GET: show the board
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.setAttribute("notices", NoticeStore.get().all());
        req.getRequestDispatcher("/WEB-INF/views/notices.jsp").forward(req, res);
    }

    @Override   // POST: add or delete, then redirect (Post/Redirect/Get)
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws IOException {
        if (!"TEACHER".equals(req.getSession().getAttribute("role"))) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Only teachers can change notices");
            return;
        }
        req.setCharacterEncoding("UTF-8");
        String action = req.getParameter("action");
        if ("add".equals(action)) {
            String title = trim(req.getParameter("title"));
            String body = trim(req.getParameter("body"));
            if (!title.isEmpty() && title.length() <= 100) {
                NoticeStore.get().add(title, body, (String) req.getSession().getAttribute("user"));
            }
        } else if ("delete".equals(action)) {
            try {
                NoticeStore.get().delete(Integer.parseInt(req.getParameter("id")));
            } catch (NumberFormatException e) {
                res.sendError(HttpServletResponse.SC_BAD_REQUEST, "Bad id");
                return;
            }
        }
        res.sendRedirect("notices");
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
