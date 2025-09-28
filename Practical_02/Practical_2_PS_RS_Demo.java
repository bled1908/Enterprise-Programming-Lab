import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Practical_2_PS_RS_Demo {

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";
   
    private static final String JDBC_DRIVER = "com.mysql.cj.jdbc.Driver";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/enterprise_lab?useSSL=false&serverTimezone=UTC"; 
    private static final String USER = "root";    
    private static final String PASS = "your_password";

    private static void printVerificationDetails() {
        System.out.println("\n" + "*".repeat(65));
        System.out.println("*************** Verification Details ***************");
        System.out.println("Student: " + STUDENT_NAME);
        System.out.println("Enrollment: " + ENROLLMENT_NO);
        System.out.println("Division: " + DIVISION);
        System.out.println("*************** Practical 2: PreparedStatement & ResultSet ***************");
        System.out.println("*".repeat(65) + "\n");
    }

    private static void setupDatabase(Connection conn) throws SQLException {
        try (Statement stmt = conn.createStatement()) {
            // Re-create the table (DDL)
            String dropSql = "DROP TABLE IF EXISTS EMPLOYEE";
            String createSql = "CREATE TABLE EMPLOYEE " +
                     "(id INT NOT NULL, " +
                     " name VARCHAR(100), " + 
                     " designation VARCHAR(50), " + 
                     " salary DECIMAL(10, 2), " + 
                     " PRIMARY KEY ( id ))";
            stmt.executeUpdate(dropSql);
            stmt.executeUpdate(createSql);
            System.out.println("1. Database setup: Table 'EMPLOYEE' created.");
            
            String insertSql = "INSERT INTO EMPLOYEE (id, name, designation, salary) VALUES (?, ?, ?, ?)";
            try (PreparedStatement pstmt = conn.prepareStatement(insertSql)) {
                
                Object[][] employees = {
                    {101, "Alice Johnson", "Manager", 75000.00},
                    {102, "Bob Williams", "Developer", 62000.00},
                    {103, "Charlie Davis", "Analyst", 58000.00},
                    {104, "Diana Prince", "Developer", 71000.00}
                };
                
                System.out.println("2. Inserting Sample Data:");
                for (Object[] emp : employees) {
                    pstmt.setInt(1, (int)emp[0]);
                    pstmt.setString(2, (String)emp[1]);
                    pstmt.setString(3, (String)emp[2]);
                    pstmt.setDouble(4, (Double)emp[3]);
                    pstmt.executeUpdate();
                    System.out.printf("   -> Inserted: %s (%s)\n", emp[1], emp[2]);
                }
            }
        }
    }

    private static void searchEmployeeByDesignation(Connection conn, String designation) throws SQLException {
        String sql = "SELECT id, name, salary FROM EMPLOYEE WHERE designation = ?";
        
        System.out.println("\n3. Executing Search Query (Designation: " + designation + "):");
        System.out.println("-----------------------------------------------------------------");

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, designation);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                
                int count = 0;
                System.out.println("ID  | Name            | Salary");
                System.out.println("----|-----------------|-----------");

                while (rs.next()) {
                    int id = rs.getInt("id");
                    String name = rs.getString("name");
                    double salary = rs.getDouble("salary");

                    System.out.printf("%3d | %-15s | %,10.2f\n", id, name, salary);
                    count++;
                }
                
                if (count == 0) {
                    System.out.println("No employees found with the designation: " + designation);
                }
            }
        }
        System.out.println("-----------------------------------------------------------------");
    }

    public static void main(String[] args) {
        
        printVerificationDetails();

        try {
            Class.forName(JDBC_DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("ERROR: MySQL JDBC Driver not found.");
            return;
        }

        System.out.println("Driver loaded successfully.");
        
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASS)) {
            
            System.out.println("Connection established to MySQL Database.");

            setupDatabase(conn);
    
            searchEmployeeByDesignation(conn, "Developer");
            
            searchEmployeeByDesignation(conn, "Manager");


        } catch (SQLException e) {
            System.err.println("\n*** A Database Error Occurred ***");
            e.printStackTrace();
        } finally {
            System.out.println("\nPreparedStatement and ResultSet demonstration complete.");
        }
    }
}