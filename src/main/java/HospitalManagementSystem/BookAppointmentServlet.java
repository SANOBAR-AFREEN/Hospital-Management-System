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
	
	@WebServlet("/bookAppointment")
	public class BookAppointmentServlet extends HttpServlet {
	 @Override
	 protected void doPost(HttpServletRequest request, HttpServletResponse response)
	throws ServletException, IOException {

	 response.setContentType("text/html;charset=UTF-8");
	 PrintWriter out = response.getWriter();

	out.println("<!DOCTYPE html><html><head><title>Book Appointment</title></head><body>");

 try {
 int patientId = Integer.parseInt(request.getParameter("patientId")); //[span_45](start_span)[span_45](end_span)[span_46](start_span)[span_46](end_span)
 int doctorId = Integer.parseInt(request.getParameter("doctorId")); //[span_47](start_span)[span_47](end_span)[span_48](start_span)[span_48](end_span)
 String appointmentDate = request.getParameter("appointmentDate"); //[span_49](start_span)[span_49](end_span)[span_50](start_span)[span_50](end_span)

	 try (Connection conn = DBConnection.getConnection()) {
	 if (existsById(conn, "patients", patientId) && existsById(conn, "doctors", doctorId)) { //[span_51](start_span)[span_51](end_span)[span_52](start_span)[span_52](end_span)[span_53](start_span)[span_53](end_span)[span_54](start_span)[span_54](end_span)
	 if (isDoctorAvailable(conn, doctorId, appointmentDate)) { //[span_55](start_span)[span_55](end_span)[span_56](start_span)[span_56](end_span)[span_57](start_span)[span_57](end_span)
	 String insertQuery = "INSERT INTO appointments(patient_id, doctor_id, appointment_date) VALUES(?, ?, ?)"; //[span_58](start_span)[span_58](end_span)[span_59](start_span)[span_59](end_span)
	try (PreparedStatement ps = conn.prepareStatement(insertQuery)) {
	ps.setInt(1, patientId); //[span_60](start_span)[span_60](end_span)[span_61](start_span)[span_61](end_span)
	ps.setInt(2, doctorId); //[span_62](start_span)[span_62](end_span)[span_63](start_span)[span_63](end_span)
	ps.setString(3, appointmentDate); //[span_64](start_span)[span_64](end_span)[span_65](start_span)[span_65](end_span)
	int rows = ps.executeUpdate();
if (rows > 0){
out.println("<h3>Appointment Booked Successfully!</h3>"); //[span_66](start_span)[span_66](end_span)[span_67](start_span)[span_67](end_span)
}else
{
out.println("<h3>Failed to Book Appointment!</h3>");
		 //[span_68](start_span)[span_68](end_span)[span_69](start_span)[span_69](end_span)
 }
 }
 } else { out.println("<h3>Doctor not available on " + appointmentDate + "!</h3>");
		 //[span_70](start_span)[span_70](end_span)[span_71](start_span)[span_71](end_span)[span_72](start_span)[span_72](end_span)
	}
 } else {
 out.println("<h3>Either doctor or patient does not exist!</h3>");
		  //[span_73](start_span)[span_73](end_span)[span_74](start_span)[span_74](end_span)[span_75](start_span)[span_75](end_span)
	}
 }
 } catch (NumberFormatException e) {
	out.println("<h3>Invalid Patient ID or Doctor ID!</h3>");
	 } catch (ClassNotFoundException | SQLException e) {
	e.printStackTrace();
	 out.println("<h3>Database Error: " + e.getMessage() + "</h3>");
	}
 out.println("<br><a href='index.html'>Back to Home</a>");
 out.println("</body></html>");
 
			}
private boolean existsById(Connection conn, String tableName, int id) throws SQLException {
	 String query = "SELECT 1 FROM " + tableName + " WHERE id = ?"; //[span_76](start_span)[span_76](end_span)[span_77](start_span)[span_77](end_span)
	 try (PreparedStatement ps = conn.prepareStatement(query)) {
	 ps.setInt(1, id); //[span_78](start_span)[span_78](end_span)[span_79](start_span)[span_79](end_span)
	 try (ResultSet rs = ps.executeQuery()) {
	return rs.next();
	//[span_80](start_span)[span_80](end_span)[span_81](start_span)[span_81](end_span)
	 }
	 
	 }
	 
			}
	
	 

	private boolean isDoctorAvailable(Connection conn, int doctorId, String date) throws SQLException {
	 String query = "SELECT COUNT(*) FROM appointments WHERE doctor_id = ? AND appointment_date = ?"; //[span_82](start_span)[span_82](end_span)[span_83](start_span)[span_83](end_span)
	 try (PreparedStatement ps = conn.prepareStatement(query)) {
	 ps.setInt(1, doctorId); //[span_84](start_span)[span_84](end_span)[span_85](start_span)[span_85](end_span)
	 ps.setString(2, date); //[span_86](start_span)[span_86](end_span)[span_87](start_span)[span_87](end_span)
	 try (ResultSet rs = ps.executeQuery()) {
	 if (rs.next()) {
	return rs.getInt(1) == 0; //[span_88](start_span)[span_88](end_span)[span_89](start_span)[span_89](end_span)
	 }
}
}
 return false;
		  //[span_90](start_span)[span_90](end_span)[span_91](start_span)[span_91](end_span)
		 }
	}