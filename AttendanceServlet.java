import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class AttendanceServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String studentId = request.getParameter("studentid");
        String date = request.getParameter("date");
        String status = request.getParameter("status");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/MiniPortalDB","root","password");

            PreparedStatement ps = conn.prepareStatement(
                    "INSERT INTO Attendance (StudentID, Date, Status) VALUES (?,?,?)");
            ps.setInt(1,Integer.parseInt(studentId));
            ps.setDate(2, java.sql.Date.valueOf(date));
            ps.setString(3, status);

            int result = ps.executeUpdate();
            if(result > 0) {
                out.println("<h2>Attendance recorded successfully!</h2>");
                out.println("<a href='attendance.jsp'>Add More</a>");
            }

            ps.close();
            conn.close();
        } catch(Exception e) {
            out.println("Error: " + e.getMessage());
        }
    }
}
