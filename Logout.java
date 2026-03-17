import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class Logout extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        response.getWriter().println("You have been logged out. <a href='login1.html'>Login again</a>");
    }
}