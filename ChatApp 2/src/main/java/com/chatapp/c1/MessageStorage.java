/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chatapp.c1;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Anathi
 */
class MessageStorage {

    private static final String FILE_NAME = "messages.json";
    
    // Append a single message to the file
    public void storeMessage(Message msg) {
        List<Message> all = loadAllMessages();
        all.add(msg);
        saveToFile(all);
    }
    
    // Load all messages from JSON file
    public List<Message> loadAllMessages() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return new ArrayList<>();
        
        List<Message> messages = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            StringBuilder json = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) json.append(line);
            String content = json.toString().trim();
            
            if (content.startsWith("[") && content.endsWith("]")) {
                content = content.substring(1, content.length() - 1);
                if (!content.isEmpty()) {
                    String[] parts = content.split("\\},\\{");
                    for (String part : parts) {
                        Message m = parseMessage(part);
                        if (m != null) messages.add(m);
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading messages: " + e.getMessage());
        }
        return messages;
    }
    
    // Manual JSON parser for simplicity (no external libs)
    private Message parseMessage(String jsonPart) {
        try {
            String msgId = extract(jsonPart, "messageId");
            String msgNum = extract(jsonPart, "messageNumber");
            String recip = extract(jsonPart, "recipient");
            String text = extract(jsonPart, "messageText");
            String hash = extract(jsonPart, "messageHash");
            String stat = extract(jsonPart, "status");
            if (msgId == null || recip == null || text == null) return null;
            Message m = new Message(Integer.parseInt(msgNum), recip, text);
            // Use reflection or package-private setter? We'll just return partial.
            // For Part 3 we will need the stored data anyway.
            return m;
        } catch (Exception e) { return null; }
    }
    
    private String extract(String json, String key) {
        String search = "\"" + key + "\":\"";
        int start = json.indexOf(search);
        if (start == -1) return null;
        start += search.length();
        int end = json.indexOf("\"", start);
        return (end == -1) ? null : json.substring(start, end);
    }
    
    private void saveToFile(List<Message> messages) {
        try (PrintWriter out = new PrintWriter(new FileWriter(FILE_NAME))) {
            out.println("[");
            for (int i = 0; i < messages.size(); i++) {
                Message m = messages.get(i);
                out.println("  {");
                out.println("    \"messageId\": \"" + m.getMessageId() + "\",");
                out.println("    \"messageNumber\": \"" + m.getMessageNumber() + "\",");
                out.println("    \"recipient\": \"" + m.getRecipient() + "\",");
                out.println("    \"messageText\": \"" + escape(m.getMessageText()) + "\",");
                out.println("    \"messageHash\": \"" + m.getMessageHash() + "\",");
                out.println("    \"status\": \"" + m.getStatus() + "\"");
                out.print("  }");
                if (i < messages.size() - 1) out.println(",");
                else out.println();
            }
            out.println("]");
        } catch (IOException e) {
            System.err.println("Error saving: " + e.getMessage());
        }
    }
    
    private String escape(String s) {
        return s.replace("\"", "\\\"");
    }
}
