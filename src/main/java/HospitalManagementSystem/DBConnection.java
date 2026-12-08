package HospitalManagementSystem;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
 private static final String URL = "jdbc:mysql://localhost:3306/hospital";
 private static final String USERNAME = "root";
 private static final String PASSWORD = "root"; // aapka password[span_11](start_span)[span_11](end_span)             Admin@123

 public static Connection getConnection() throws ClassNotFoundException, SQLException {
 Class.forName("com.mysql.cj.jdbc.Driver"); //[span_12](start_span)[span_12](end_span)
  return DriverManager.getConnection(URL, USERNAME, PASSWORD);
  
  
 }
}
