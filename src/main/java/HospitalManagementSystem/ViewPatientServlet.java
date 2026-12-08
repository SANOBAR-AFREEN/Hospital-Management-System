package HospitalManagementSystem;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/viewPatients")
public class ViewPatientServlet extends HttpServlet {

@Override
protected void doGet(HttpServletRequest request, HttpServletResponse response)
throws ServletException, IOException {

 response.setContentType("text/html;charset=UTF-8");
 PrintWriter out = response.getWriter();

 out.println("<!DOCTYPE html><html><head><title>Patients</title></head><body>");
 out.println("<h2>Patients List</h2>");
 out.println("<table border='1' cellpadding='8' cellspacing='0'>");
 out.println("<tr><th>Patient Id</th><th>Name</th><th>Age</th><th>Gender</th></tr>"); //[span_23](start_span)[span_23](end_span)[span_24](start_span)[span_24](end_span)

 String query = "SELECT id, name, age, gender FROM patients"; //[span_25](start_span)[span_25](end_span)[span_26](start_span)[span_26](end_span)

 try (Connection conn = DBConnection.getConnection();
 PreparedStatement ps = conn.prepareStatement(query);
 ResultSet rs = ps.executeQuery()) {

 while (rs.next()) {
out.println("<tr>");
 out.println("<td>" + rs.getInt("id") + "</td>"); //[span_27](start_span)[span_27](end_span)[span_28](start_span)[span_28](end_span)
out.println("<td>" + rs.getString("name") + "</td>"); //[span_29](start_span)[span_29](end_span)[span_30](start_span)[span_30](end_span)
 out.println("<td>" + rs.getInt("age") + "</td>"); //[span_31](start_span)[span_31](end_span)[span_32](start_span)[span_32](end_span)
 out.println("<td>" + rs.getString("gender") + "</td>"); //[span_33](start_span)[span_33](end_span)[span_34](start_span)[span_34](end_span)
  out.println("</tr>");
  
}
 } catch (ClassNotFoundException | SQLException e) {
 e.printStackTrace();
 out.println("<p>Error loading patients: " + e.getMessage() + "</p>");
 }

 out.println("</table>");
 out.println("<br><a href='index.html'>Back to Home</a>");
 out.println("</body></html>");
 
		 
		 
		 
}
}