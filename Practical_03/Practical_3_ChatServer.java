/**
 * Practical 3, Part B: Network Programming - Chat Server
 * Implements a simple echo server using ServerSocket and Socket class.
 * NOTE: This is a standalone application, not a Servlet. Run this first.
 */

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.io.IOException;

public class Practical_3_ChatServer {

    private static final String STUDENT_NAME = "Subhadeep Roy";
    private static final String ENROLLMENT_NO = "2303051050922";
    private static final String DIVISION = "5A1";
    
    private static final int PORT = 9876;

    private static void printVerificationDetails() {
        System.out.println("\n" + "*".repeat(65));
        System.out.println("*************** Verification Details ***************");
        System.out.println("Student: " + STUDENT_NAME);
        System.out.println("Enrollment: " + ENROLLMENT_NO);
        System.out.println("Division: " + DIVISION);
        System.out.println("*************** Practical 3 - Chat Server Part B ***************");
        System.out.println("*".repeat(65) + "\n");
    }

    public static void main(String[] args) {
        printVerificationDetails();
        
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Chat Server Started on port " + PORT + ".");
            System.out.println("Waiting for clients...");

            while (true) {
                Socket clientSocket = serverSocket.accept(); 
                System.out.println("Client connected: " + clientSocket);

                handleClient(clientSocket);
            }
        } catch (IOException e) {
            System.err.println("Could not listen on port " + PORT);
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket) {
        try (
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            Socket socket = clientSocket 
        ) {
            String inputLine;
            while ((inputLine = in.readLine()) != null) {
                if ("exit".equalsIgnoreCase(inputLine)) {
                    break;
                }
                System.out.println("Client [" + clientSocket.getPort() + "]: " + inputLine);
                out.println(inputLine); 
            }
            
            System.out.println("Client disconnected: " + clientSocket.getPort());
        } catch (IOException e) {
            System.err.println("Error handling client connection: " + e.getMessage());
        }
    }
}
