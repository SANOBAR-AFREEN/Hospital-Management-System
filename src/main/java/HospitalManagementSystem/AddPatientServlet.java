package HospitalManagementSystem;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/addPatient")
public class AddPatientServlet extends HttpServlet {

	@Override
protected void doPost(HttpServletRequest request, HttpServletResponse response)
 throws ServletException, IOException {

 response.setContentType("text/html;charset=UTF-8");
PrintWriter out = response.getWriter();

 String name = request.getParameter("name");
 String ageParam = request.getParameter("age");
 String gender = request.getParameter("gender");

 out.println("<!DOCTYPE html><html><head><title>Add Patient</title></head><body>");

 try {
 int age = Integer.parseInt(ageParam);
 String query = "INSERT INTO patients(name, age, gender) VALUES(?, ?, ?)"; //[span_13](start_span)[span_13](end_span)[span_14](start_span)[span_14](end_span)

 try (Connection conn = DBConnection.getConnection();
 PreparedStatement ps = conn.prepareStatement(query)) {

ps.setString(1, name); //[span_15](start_span)[span_15](end_span)[span_16](start_span)[span_16](end_span)
 ps.setInt(2, age); //[span_17](start_span)[span_17](end_span)[span_18](start_span)[span_18](end_span)
 ps.setString(3, gender); //[span_19](start_span)[span_19](end_span)[span_20](start_span)[span_20](end_span)

 int rows = ps.executeUpdate();
 if (rows > 0) {
 out.println("<h3>Patient Added Successfully!</h3>"); //[span_21](start_span)[span_21](end_span)
 } else {
 out.println("<h3>Failed to add Patient!</h3>"); //[span_22](start_span)[span_22](end_span)
}
 }
 } catch (NumberFormatException e) {
 out.println("<h3>Invalid age entered!</h3>");
 } catch (ClassNotFoundException | SQLException e) {
 e.printStackTrace();
 out.println("<h3>Database Error: " + e.getMessage() + "</h3>");
}

 out.println("<br><a href='index.html'>Back to Home</a>");
 out.println("</body></html>"		 );
 
		
 
 
 }
}
