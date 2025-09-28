/**
 * Practical 3, Part A: Advanced Servlet Programming
 * Demonstrates: Hello World, Request Details, Forms, Authentication, Cookies, and Sessions.
 * The core logic for handling the entire web application flow.
 */

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Enumeration;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class Practical_3_AuthServlet extends HttpServlet {
    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";

    private static final String VALID_USER = "subha";
    private static final String VALID_PASS = "epj123";

    private void printConsoleVerification() {
        System.out.println("\n" + "*".repeat(65));
        System.out.println("*************** Verification Details ***************");
        System.out.println("Student: " + STUDENT_NAME);
        System.out.println("Enrollment: " + ENROLLMENT_NO);
        System.out.println("Division: " + DIVISION);
        System.out.println("*************** Practical 3 - Servlet Part A ***************");
        System.out.println("*".repeat(65) + "\n");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        printConsoleVerification();
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
    
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            
            HttpSession session = request.getSession(true);
            session.setAttribute("user", username);
            
            Cookie lastVisitCookie = new Cookie("lastVisit", new Date().toString().replace(' ', '_'));
            lastVisitCookie.setMaxAge(60*60*24*7); 
            response.addCookie(lastVisitCookie); 
            
            out.println("<h1>Welcome, " + username + "!</h1>");
            out.println("<p>Your last visit cookie was set.</p>");
            out.println("<p>Your session ID is: <b>" + session.getId() + "</b></p>");
            out.println("<p>Session Created Time: " + new Date(session.getCreationTime()) + "</p>");
            displayRequestDetails(request, out);
            
        } else {
            out.println("<h1>Login Failed!</h1>");
            out.println("<p>Invalid username or password.</p>");
            out.println("<p><a href='login.html'>Try again</a></p>");
        }
        
        out.println("<div style='border: 1px dashed #E57373; padding: 10px; margin-top: 20px; font-weight: bold;'>");
        out.println("Verification: Name: " + STUDENT_NAME + " | Enrollment: " + ENROLLMENT_NO + " | Division: " + DIVISION);
        out.println("</div>");
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        printConsoleVerification();
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession(false); 
        String user = (session != null && session.getAttribute("user") != null) ? 
                      (String)session.getAttribute("user") : null;
        
        out.println("<h1>Servlet Execution Success (GET Request)</h1>");

        if (user != null) {
            out.println("<h2>Welcome back, " + user + "! (Session Active)</h2>");
            out.println("<p>Session ID: <b>" + session.getId() + "</b></p>");
            out.println("<p>Session Creation Time: " + new Date(session.getCreationTime()) + "</p>");

            Cookie[] cookies = request.getCookies();
            String lastVisit = "N/A (First Visit or Cookie Expired)";
            if (cookies != null) {
                for (Cookie cookie : cookies) {
                    if (cookie.getName().equals("lastVisit")) {
                        lastVisit = cookie.getValue().replace('_', ' ');
                        break;
                    }
                }
            }
            out.println("<p><b>Last visited (Cookie):</b> " + lastVisit + "</p>");
            
        } else {
            out.println("<h2>Hello World!</h2>");
            out.println("<p>You are not logged in. <a href='login.html'>Please Login</a></p>");
        }
 
        displayRequestDetails(request, out);

        out.println("<div style='border: 1px dashed #E57373; padding: 10px; margin-top: 20px; font-weight: bold;'>");
        out.println("Verification: Name: " + STUDENT_NAME + " | Enrollment: " + ENROLLMENT_NO + " | Division: " + DIVISION);
        out.println("</div>");
    }

    private void displayRequestDetails(HttpServletRequest request, PrintWriter out) {
        out.println("<h3>Request Header Details</h3>");
        out.println("<p><b>Method:</b> " + request.getMethod() + "</p>");
        out.println("<p><b>URI:</b> " + request.getRequestURI() + "</p>");
        out.println("<ul>");
        
        Enumeration<String> headerNames = request.getHeaderNames();
        while (headerNames.hasMoreElements()) {
            String headerName = headerNames.nextElement();
            out.println("<li><b>" + headerName + ":</b> " + request.getHeader(headerName) + "</li>");
        }
        out.println("</ul>");
    }
}
