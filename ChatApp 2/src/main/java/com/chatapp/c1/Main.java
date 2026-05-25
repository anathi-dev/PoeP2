/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chatapp.c1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
 
public class Main {
        
    private static List<Message> sentMessages = new ArrayList<>();
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login login = new Login();
        
        // === Registration (Part 1) ===
        System.out.println("=== QUICKCHAT REGISTRATION ===");
        System.out.print("First name: ");
        String first = scanner.nextLine();
        System.out.print("Last name: ");
        String last = scanner.nextLine();
        System.out.print("Username (must contain _ and ≤5 chars): ");
        String user = scanner.nextLine();
        System.out.print("Password (≥8 chars, 1 upper, 1 digit, 1 special): ");
        String pass = scanner.nextLine();
        System.out.print("Cell phone (+27 followed by 9 digits): ");
        String phone = scanner.nextLine();
        
        String regMsg = login.registerUser(user, pass, phone, first, last);
        System.out.println(regMsg);
        if (!login.isRegistered()) {
            System.out.println("Registration failed. Exiting.");
            return;
        }
        
        // === Login ===
        System.out.println("\n=== LOGIN ===");
        int attempts = 0;
        boolean loggedIn = false;
        while (attempts < 3 && !loggedIn) {
            System.out.print("Username: ");
            String loginUser = scanner.nextLine();
            System.out.print("Password: ");
            String loginPass = scanner.nextLine();
            String status = login.returnLoginStatus(loginUser, loginPass);
            System.out.println(status);
            if (login.loginUser(loginUser, loginPass)) {
                loggedIn = true;
            } else {
                attempts++;
            }
        }
        if (!loggedIn) {
            System.out.println("Too many failed attempts. Exiting.");
            return;
        }
        
        // === Part 2: Messaging ===
        System.out.println("\nWelcome to QuickChat.");
        MessageStorage storage = new MessageStorage();
        boolean running = true;
        
        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Send Messages");
            System.out.println("2. Show recently sent messages (Coming Soon)");
            System.out.println("3. Quit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            
            switch (choice) {
                case 1:
                    sendMessages(scanner, storage);
                    break;
                case 2:
                    System.out.println("Coming Soon.");
                    break;
                case 3:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }
        scanner.close();
    }
    
    private static void sendMessages(Scanner scanner, MessageStorage storage) {
        System.out.print("How many messages do you want to send? ");
        int total = scanner.nextInt();
        scanner.nextLine();
        
        // For loop – required by rubric (message number = loop counter)
        for (int i = 0; i < total; i++) {
            System.out.println("\n--- Message " + (i+1) + " ---");
            System.out.print("Recipient cell number (+27...): ");
            String recip = scanner.nextLine();
            System.out.print("Message text (max 250 characters): ");
            String text = scanner.nextLine();
            
            // Length validation
            if (text.length() > 250) {
                int excess = text.length() - 250;
                System.out.println("Message exceeds 250 characters by " + excess + "; please reduce the size.");
                i--; // retry this message
                continue;
            }
            
            // Create message (messageNumber = i, starts at 0)
            Message msg = new Message(i, recip, text);
            
            // Validate recipient number
            String recipCheck = msg.checkRecipientCell();
            System.out.println(recipCheck);
            if (recipCheck.contains("incorrectly")) {
                System.out.println("Please re‑enter with a valid international number.");
                i--;
                continue;
            }
            
            // Show auto-generated fields
            System.out.println("Generated Message ID: " + msg.getMessageId());
            System.out.println("Generated Message Hash: " + msg.getMessageHash());
            
            // User decides send/disregard/store
            String actionResult = msg.sentMessage(scanner, storage);
            System.out.println(actionResult);
            
            // If sent, add to list and display details
            if ("SENT".equals(msg.getStatus())) {
                sentMessages.add(msg);
                System.out.println(msg.printMessage());
            }
        }
        
        System.out.println("\nTotal messages sent this session: " + Message.returnTotalMessages());
    }
}