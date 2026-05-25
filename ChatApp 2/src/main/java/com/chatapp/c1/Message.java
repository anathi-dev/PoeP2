/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chatapp.c1;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author Anathi
 */

public class Message {

    private static int totalMessagesSent = 0;
    
    private String messageId;
    private int messageNumber;          
    private String recipient;
    private String messageText;
    private String messageHash;
    private String status;           
    
    public Message(int messageNumber, String recipient, String messageText) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.messageText = messageText;
        this.messageId = generateMessageId();
        this.messageHash = createMessageHash();
    }
    
    // Generate a random 10-digit number as a string
    private String generateMessageId() {
        Random rand = new Random();
        long id = 1_000_000_000L + (long)(rand.nextDouble() * 9_000_000_000L);
        return String.valueOf(id);
    }
    
    public boolean checkMessageID() {
        return messageId != null && messageId.length() <= 10;
    }
    
    // Reuse Login's phone validator
    public String checkRecipientCell() {
        Login tempLogin = new Login();
        if (tempLogin.checkCellPhoneNumber(recipient)) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number incorrectly formatted or does not contain an international code. Please correct the number and try again.";
        }
    }
   
    public String createMessageHash() {
        String firstTwo = messageId.substring(0, 2);
        String num = String.valueOf(messageNumber);
        String[] words = messageText.split("\\s+");
        String firstWord = words[0].replaceAll("[^A-Za-z]", "");
        String lastWord = words[words.length-1].replaceAll("[^A-Za-z]", "");
        String wordPart = (firstWord + lastWord).toUpperCase();
        return firstTwo + ":" + num + ":" + wordPart;
    }
    
    // User chooses action: 1=Send, 2=Disregard, 3=Store
    public String sentMessage(Scanner scanner, MessageStorage storage) {
        System.out.println("\n--- Message Options ---");
        System.out.println("1. Send Message");
        System.out.println("2. Disregard Message (Press 0 to delete)");
        System.out.println("3. Store Message to send later");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                status = "SENT";
                totalMessagesSent++;
                return "Message successfully sent.";
            case 2:
                status = "DISREGARDED";
                return "Press 0 to delete the message.";
            case 3:
                status = "STORED";
                storage.storeMessage(this);
                return "Message successfully stored.";
            default:
                status = "DISREGARDED";
                return "Invalid option. Message disregarded.";
        }
    }
    
    // Displays message details in required order: ID, Hash, Recipient, Message
    public String printMessage() {
        return "\n=================================" +
               "\nMessage ID: " + messageId +
               "\nMessage Hash: " + messageHash +
               "\nRecipient: " + recipient +
               "\nMessage: " + messageText +
               "\n=================================";
    }
    
    public static int returnTotalMessages() {
        return totalMessagesSent;
    }
    
    public static void resetTotalMessages() {
        totalMessagesSent = 0;
    }
    
    // Getters for JSON storage and tests
    public String getMessageId() { return messageId; }
    public int getMessageNumber() { return messageNumber; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}