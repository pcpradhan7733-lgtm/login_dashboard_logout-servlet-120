import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class Dashboard extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);

        if (session != null && session.getAttribute("user") != null) {
            String user = (String) session.getAttribute("user");
            response.getWriter().println("Welcome, " + user + "! <a href='logoutservlet'>Logout</a>");
        } else {
            response.sendRedirect("login1.html");
        }
    }
}