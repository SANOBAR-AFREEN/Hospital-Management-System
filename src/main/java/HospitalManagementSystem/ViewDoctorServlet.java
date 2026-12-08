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

	@WebServlet("/viewDoctors")
	public class ViewDoctorServlet extends HttpServlet {

	@Override
	 protected void doGet(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {

	 response.setContentType("text/html;charset=UTF-8");
	 PrintWriter out = response.getWriter();

	 out.println("<!DOCTYPE html><html><head><title>Doctors</title></head><body>");
	 out.println("<h2>Doctors List</h2>");
	 out.println("<table border='1' cellpadding='8' cellspacing='0'>");
	 out.println("<tr><th>Doctor Id</th><th>Name</th><th>Specialization</th></tr>"); //[span_35](start_span)[span_35](end_span)[span_36](start_span)[span_36](end_span)

	 String query = "SELECT id, name, specialization FROM doctors"; //[span_37](start_span)[span_37](end_span)[span_38](start_span)[span_38](end_span)

	 try (Connection conn = DBConnection.getConnection();
	 PreparedStatement ps = conn.prepareStatement(query);
	 ResultSet rs = ps.executeQuery()) {

	 while (rs.next()) {
	 out.println("<tr>");
	 out.println("<td>" + rs.getInt("id") + "</td>"); //[span_39](start_span)[span_39](end_span)[span_40](start_span)[span_40](end_span)
	 out.println("<td>" + rs.getString("name") + "</td>"); //[span_41](start_span)[span_41](end_span)[span_42](start_span)[span_42](end_span)
	out.println("<td>" + rs.getString("specialization") + "</td>"); //[span_43](start_span)[span_43](end_span)[span_44](start_span)[span_44](end_span)
	 out.println("</tr>");
	 
	
	
	 }
	} catch (ClassNotFoundException | SQLException e) {
	 e.printStackTrace();
	 out.println("<p>Error loading doctors: " + e.getMessage() + "</p>");
	}

	 out.println("</table>");
	 out.println("<br><a href='index.html'>Back to Home</a>");
	 out.println("</body></html>");
	 ;
			 
			 }
	}