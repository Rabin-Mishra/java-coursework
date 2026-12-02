package cosmos;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

@WebServlet(urlPatterns = "/life", loadOnStartup = 1,
    initParams = @WebInitParam(name = "college",
                               value = "Cosmos College"))
public class LifeCycleServlet extends HttpServlet {
    private final AtomicInteger hits = new AtomicInteger();   // shared by all threads
    private String college;

    @Override
    public void init() throws ServletException {              // once
        college = getInitParameter("college");
        System.out.println("init()    : created for " + college);
    }

    @Override
    protected void service(HttpServletRequest req,
            HttpServletResponse res)                           // per request
            throws ServletException, IOException {
        System.out.println("service() : request #"
            + hits.incrementAndGet() + " " + req.getMethod()
            + " on " + Thread.currentThread().getName());
        super.service(req, res);                    // -> doGet / doPost
    }

    @Override
    protected void doGet(HttpServletRequest req,
            HttpServletResponse res) throws IOException {
        res.setContentType("text/plain;charset=UTF-8");
        res.getWriter().println(college + " - request #" + hits);
    }

    @Override
    public void destroy() {                                    // once
        System.out.println("destroy() : served " + hits
                           + " requests");
    }
}
