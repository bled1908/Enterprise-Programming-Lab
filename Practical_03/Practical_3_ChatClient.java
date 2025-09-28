/**
 * Practical 3, Part B: Network Programming - Chat Client
 * Implements a client to connect to the Chat Server.
 * NOTE: This is a standalone application. Run this after the server.
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.io.IOException;

public class Practical_3_ChatClient {

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";
    
    private static final String HOST_NAME = "localhost";
    private static final int PORT = 9876;
    
    public static void main(String[] args) {
        System.out.println("\n" + "*".repeat(65));
        System.out.println("*************** Practical 3 - Chat Client Part B ***************");
        System.out.println("Student: " + STUDENT_NAME + " | Enrollment: " + ENROLLMENT_NO + " | Division: " + DIVISION);
        System.out.println("*".repeat(65));

        try (
            Socket socket = new Socket(HOST_NAME, PORT);
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedReader stdIn = new BufferedReader(new InputStreamReader(System.in));
        ) {
            System.out.println("Connected to the Chat Server! Type 'exit' to quit.");
            String userInput;

            while (true) {
                System.out.print("Enter message: ");
                if ((userInput = stdIn.readLine()) != null) {
                    out.println(userInput);
                    
                    if ("exit".equalsIgnoreCase(userInput)) {
                        break;
                    }
                    
                    String serverResponse = in.readLine();
                    System.out.println("Server echo: " + serverResponse);
                }
            }
        } catch (IOException e) {
            System.err.println("Could not connect to server " + HOST_NAME + " on port " + PORT);
            System.err.println("Error: Ensure the Chat Server application is running first.");
            e.printStackTrace();
        }
    }
}
