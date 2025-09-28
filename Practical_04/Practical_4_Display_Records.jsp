<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.sql.*" %>

<%!
    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";
    
    private static final String DRIVER = "oracle.jdbc.driver.OracleDriver";
    private static final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    private static final String USER = "system"; 
    private static final String PASS = "oracle_password"; 
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Practical 4 - Display Records</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #e8f5e9; padding: 20px; }
        .container { max-width: 800px; margin: 30px auto; background: white; padding: 30px; border-radius: 10px; box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1); }
        h1 { color: #4CAF50; border-bottom: 2px solid #81C784; padding-bottom: 10px; margin-bottom: 20px; }
        h2 { color: #66BB6A; margin-top: 20px; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #C8E6C9; }
        .verification { margin-top: 20px; padding: 10px; border: 1px dashed #D32F2F; background-color: #FFEBEE; font-weight: bold; }
        .demo-box { background-color: #F1F8E9; padding: 15px; border-radius: 5px; margin-bottom: 20px; }
    </style>
</head>
<body>
    <div class="container">
        <h1>JSP Integration Status (Target Page)</h1>
        
        <h2><%= request.getAttribute("message") != null ? request.getAttribute("message") : "Welcome!" %></h2>
        <p>This page was reached using the **&lt;jsp:forward&gt;** action tag from `Practical_4_Insert_Record.jsp`.</p>
        
        <div class="demo-box">
            <h2>Implicit Object and Arithmetic Demo</h2>
            
            <p><b>Request Parameter 'name' received:</b> <%= request.getParameter("name") %></p>
            <p><b>Request IP Address (Implicit Object `request`):</b> <%= request.getRemoteAddr() %></p>
            <hr>
            
            <% 
                int a = 25; 
                int b = 5; 
            %>
            <p><b>Arithmetic Demo:</b></p>
            <ul>
                <li><%= a %> + <%= b %> = <%= a + b %></li>
                <li><%= a %> / <%= b %> = <%= a / b %></li>
            </ul>
        </div>

        <h2>Employee Records (JDBC Retrieval)</h2>

        <table>
            <tr><th>ID</th><th>Name</th><th>Salary</th></tr>
            <% 
                Connection con = null;
                Statement stmt = null;
                ResultSet rs = null;
                try {
                    Class.forName(DRIVER);
                    con = DriverManager.getConnection(URL, USER, PASS);
                    stmt = con.createStatement();
                    rs = stmt.executeQuery("SELECT ID, NAME, SALARY FROM EMPLOYEE_RECORDS ORDER BY ID");

                    while (rs.next()) {
                        out.println("<tr>");
                        out.println("<td>" + rs.getInt("ID") + "</td>");
                        out.println("<td>" + rs.getString("NAME") + "</td>");
                        out.println("<td>" + rs.getDouble("SALARY") + "</td>");
                        out.println("</tr>");
                    }
                } catch (Exception e) {
                    out.println("<tr><td colspan='3' style='color:red;'>Error retrieving records: " + e.getMessage() + "</td></tr>");
                    System.err.println("Display Error: " + e.getMessage());
                } finally {
                    try {
                        if (rs != null) rs.close();
                        if (stmt != null) stmt.close();
                        if (con != null) con.close();
                    } catch (SQLException e) { 
                        // Ignored 
                    }
                }
            %>
        </table>

        <div class="verification">
            Verification: Name: <%= STUDENT_NAME %> | Enrollment: <%= ENROLLMENT_NO %> | Division: <%= DIVISION %>
        </div>
        
    </div>
</body>
</html>
