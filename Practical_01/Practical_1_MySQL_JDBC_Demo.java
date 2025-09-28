import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Practical_1_MySQL_JDBC_Demo {

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";
    
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    
    private static final String DB_URL = "jdbc:mysql://localhost:3306/enterprise_lab?useSSL=false&serverTimezone=UTC"; 
    private static final String USER = "root";    
    private static final String PASS = "your_password";

    private static void printVerificationDetails() {
        System.out.println("\n" + "*".repeat(55));
        System.out.println("*************** Verification Details ***************");
        System.out.println("Student: " + STUDENT_NAME);
        System.out.println("Enrollment: " + ENROLLMENT_NO);
        System.out.println("Division: " + DIVISION);
        System.out.println("*************** Practical 1: MySQL JDBC Demo ***************");
        System.out.println("*".repeat(55) + "\n");
    }

    private static void createTable(Connection conn) throws SQLException {
        String dropSql = "DROP TABLE IF EXISTS STUDENT_RECORD";
        String createSql = "CREATE TABLE STUDENT_RECORD " +
                     "(roll_number INTEGER not NULL, " +
                     " name VARCHAR(100), " + 
                     " subject VARCHAR(50), " + 
                     " marks INTEGER, " + 
                     " PRIMARY KEY ( roll_number ))";
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(dropSql);
            stmt.executeUpdate(createSql);
            System.out.println("1. Table 'STUDENT_RECORD' created successfully (previous table dropped).");
        }
    }

    private static void insertData(Connection conn, int roll, String name, String subject, int marks) throws SQLException {
        String sql = "INSERT INTO STUDENT_RECORD (roll_number, name, subject, marks) VALUES (?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, roll);
            pstmt.setString(2, name);
            pstmt.setString(3, subject);
            pstmt.setInt(4, marks);
            
            pstmt.executeUpdate();
            System.out.println(String.format("   -> Inserted record for %s: 1 rows affected.", name));
        }
    }

    private static void retrieveData(Connection conn) throws SQLException {
        String sql = "SELECT roll_number, name, subject, marks FROM STUDENT_RECORD ORDER BY roll_number";
        
        System.out.println("\n3. Retrieving Data:");
        System.out.println("-----------------------------------------------------");
        
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            System.out.println("Roll | Name            | Subject         | Marks");
            System.out.println("-----|-----------------|-----------------|------");

            while (rs.next()) {
                int roll = rs.getInt("roll_number");
                String name = rs.getString("name");
                String subject = rs.getString("subject");
                int marks = rs.getInt("marks");
                
                System.out.printf("%4d | %-15s | %-15s | %5d\n", roll, name, subject, marks);
            }
        }
        System.out.println("-----------------------------------------------------");
    }

    public static void main(String[] args) {
        
        printVerificationDetails();

        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: MySQL JDBC Driver not found.");
            e.printStackTrace();
            return;
        }

        System.out.println("Driver loaded successfully.");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            
            System.out.println("Connection established to MySQL Database.");

            createTable(conn);
            
            System.out.println("\n2. Inserting Data:");
            insertData(conn, 10, "Rohan Sharma", "EP", 85);
            insertData(conn, 20, "Priya Singh", "EP", 92);
            insertData(conn, 30, "Subhadeep Roy", "EP", 95);

            retrieveData(conn);

        } catch (SQLException e) {
            System.err.println("\n*** A Database Error Occurred ***");
            e.printStackTrace();
        } finally {
            System.out.println("\nMySQL JDBC demonstration complete.");
        }
    }
}
