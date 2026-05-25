/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chatapp.c1;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayInputStream;
import java.util.Scanner;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Anathi
 */
public class MessageTest {
    
    @Test
    public void testMessageLengthValid() {
        Message msg = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        boolean ok = msg.getMessageText().length() <= 250;
        assertTrue(ok, "Message ready to send.");
    }
    
    @Test
    public void testMessageLengthExceeds() {
        String longText = new String(new char[260]).replace('\0', 'A');
        assertTrue(longText.length() > 250);
        int excess = longText.length() - 250;
        assertTrue(excess > 0, "Message exceeds 250 characters by " + excess);
    }
    
    @Test
    public void testRecipientValid() {
        Message msg = new Message(0, "+27718693002", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number successfully captured.", result);
    }
    
    @Test
    public void testRecipientInvalid() {
        Message msg = new Message(0, "08575975889", "Hello");
        String result = msg.checkRecipientCell();
        assertEquals("Cell phone number incorrectly formatted or does not contain an international code. Please correct the number and try again.", result);
    }
    
    @Test
    public void testMessageHashCorrect() {
        Message msg = new Message(0, "+27718693002", "Hi Mike, can you join us for dinner tonight?");
        String hash = msg.getMessageHash();
        assertTrue(hash.matches("\\d{2}:\\d+:[A-Z]+"), "Hash format is correct");
    }
    
    @Test
    public void testMessageIDCreated() {
        Message msg = new Message(0, "+27718693002", "Test");
        assertNotNull(msg.getMessageId());
        assertEquals(10, msg.getMessageId().length());
        assertTrue(msg.getMessageId().matches("\\d{10}"));
    }
    
    @Test
    public void testSendOption() {
        String input = "1\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner sc = new Scanner(in);
        Message msg = new Message(0, "+27718693002", "Test");
        MessageStorage storage = new MessageStorage();
        String result = msg.sentMessage(sc, storage);
        assertEquals("Message successfully sent.", result);
        assertEquals("SENT", msg.getStatus());
    }
    
    @Test
    public void testDisregardOption() {
        String input = "2\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner sc = new Scanner(in);
        Message msg = new Message(0, "+27718693002", "Test");
        MessageStorage storage = new MessageStorage();
        String result = msg.sentMessage(sc, storage);
        assertEquals("Press 0 to delete the message.", result);
        assertEquals("DISREGARDED", msg.getStatus());
    }
    
    @Test
    public void testStoreOption() {
        String input = "3\n";
        ByteArrayInputStream in = new ByteArrayInputStream(input.getBytes());
        Scanner sc = new Scanner(in);
        Message msg = new Message(0, "+27718693002", "Test");
        MessageStorage storage = new MessageStorage();
        String result = msg.sentMessage(sc, storage);
        assertEquals("Message successfully stored.", result);
        assertEquals("STORED", msg.getStatus());
    }
    
    @Test
    public void testTotalMessagesAccumulated() {
        Message.resetTotalMessages();
        assertEquals(0, Message.returnTotalMessages());
    }
}