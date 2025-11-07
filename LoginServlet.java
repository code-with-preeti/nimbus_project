import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.sql.*;

public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/MiniPortalDB","root","password");

            PreparedStatement ps = conn.prepareStatement(
                "SELECT * FROM Users WHERE Username=? AND Password=?");
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if(rs.next()) {
                out.println("<h2>Welcome, " + username + "!</h2>");
                out.println("<a href='EmployeeServlet'>View Employees</a><br>");
                out.println("<a href='attendance.jsp'>Student Attendance</a>");
            } else {
                out.println("<h2>Invalid username or password!</h2>");
                out.println("<a href='login.html'>Try Again</a>");
            }

            rs.close();
            ps.close();
            conn.close();
        } catch(Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
