import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;

public class Login extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        if ("n".equals(username) && "1234".equals(password)) {
           HttpSession session = request.getSession();
           session.setAttribute("user", username);
           response.sendRedirect("dashboardservlet");
        } else {
           response.setContentType("text/html");
           PrintWriter out = response.getWriter();
           out.println("<html><body>");
           out.println("<h3>Invalid credentials.</h3>");
           out.println("<a href='login1.html'>Try again</a>");
           out.println("</body></html>");
        }
    }
}