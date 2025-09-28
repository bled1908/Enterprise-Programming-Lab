<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*, java.util.Date" %>

<%!
    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";

    private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe"; 
    private static final String USER = "system"; 
    private static final String PASS = "oracle_password";
%>

<%details in the console (useful during execution)
    System.out.println("\n" + "#".repeat(60));
    System.out.println("### Verification: " + STUDENT_NAME + " - " + ENROLLMENT_NO + " - " + DIVISION + " ###");
    System.out.println("### Processing JSP Page: Insertion Logic ###");
    System.out.println("#".repeat(60));

    String empIdStr = request.getParameter("empId");
    String name = request.getParameter("name");
    String salaryStr = request.getParameter("salary");

    if (empIdStr != null && name != null && salaryStr != null) {
        Connection con = null;
        PreparedStatement ps = null;

        try {
            Class.forName(DRIVER);
            con = DriverManager.getConnection(URL, USER, PASS);

            Statement stmt = con.createStatement();
            try {
                stmt.execute("CREATE TABLE EMPLOYEE_RECORDS (ID NUMBER PRIMARY KEY, NAME VARCHAR2(100), SALARY NUMBER)");
                System.out.println("Created table EMPLOYEE_RECORDS.");
            } catch (SQLException e) {
                // Ignore if table already exists (expected error in real scenarios)
            } finally {
                stmt.close();
            }

            String sql = "INSERT INTO EMPLOYEE_RECORDS (ID, NAME, SALARY) VALUES (?, ?, ?)";
            ps = con.prepareStatement(sql);
            
            int empId = Integer.parseInt(empIdStr);
            double salary = Double.parseDouble(salaryStr);

            ps.setInt(1, empId);
            ps.setString(2, name);
            ps.setDouble(3, salary);

            int rowsAffected = ps.executeUpdate();
            System.out.println("Record inserted. Rows affected: " + rowsAffected);

            request.setAttribute("message", "Success: " + rowsAffected + " record(s) inserted by " + STUDENT_NAME);
%>
<jsp:forward page="Practical_4_Display_Records.jsp" />
<%

        } catch (ClassNotFoundException e) {
            System.err.println("JDBC Driver not found: " + e.getMessage());
            request.setAttribute("error", "Error: JDBC Driver not found. Check Oracle JAR.");
        } catch (SQLException e) {
            System.err.println("Database Error: " + e.getMessage());
            request.setAttribute("error", "Error: Database problem. SQL State: " + e.getSQLState() + " Error Code: " + e.getErrorCode());
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Error: ID and Salary must be valid numbers.");
        } finally {
            try {
                if (ps != null) ps.close();
                if (con != null) con.close();
            } catch (SQLException e) {
                System.err.println("Resource closing error: " + e.getMessage());
            }
        }
    }
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Practical 4 - Record Insertion</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f0f4f8; padding: 20px; }
        .container { max-width: 600px; margin: 30px auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); }
        h1 { color: #D32F2F; border-bottom: 2px solid #D32F2F; padding-bottom: 10px; margin-bottom: 20px; }
        label { display: block; margin-bottom: 8px; font-weight: bold; color: #555; }
        input[type="text"] { width: 100%; padding: 10px; margin-bottom: 20px; border: 1px solid #ccc; border-radius: 5px; box-sizing: border-box; }
        button { background-color: #D32F2F; color: white; padding: 12px 20px; border: none; border-radius: 5px; cursor: pointer; font-size: 16px; }
        .verification { margin-top: 20px; padding: 10px; border: 1px dashed #4CAF50; background-color: #E8F5E9; font-weight: bold; }
        .error { color: #E53935; background-color: #FFEBEE; padding: 10px; border: 1px solid #E57373; margin-top: 15px; border-radius: 4px; }
    </style>
</head>
<body>
    <div class="container">
        <h1>Practical 4: JSP Record Insertion (Oracle)</h1>

        <% if (request.getAttribute("error") != null) { %>
            <div class="error">
                Insertion Failed: <%= request.getAttribute("error") %>
            </div>
        <% } %>
        
        <form method="POST">
            <label for="empId">Employee ID (Number):</label>
            <input type="text" id="empId" name="empId" required value="103">

            <label for="name">Employee Name (String):</label>
            <input type="text" id="name" name="name" required value="<%= STUDENT_NAME %>">

            <label for="salary">Employee Salary (Number):</label>
            <input type="text" id="salary" name="salary" required value="85000">

            <button type="submit">Insert Record & Forward</button>
        </form>

        <div class="verification">
            Verification: Name: <%= STUDENT_NAME %> | Enrollment: <%= ENROLLMENT_NO %> | Division: <%= DIVISION %>
        </div>
        
    </div>
</body>
</html>
