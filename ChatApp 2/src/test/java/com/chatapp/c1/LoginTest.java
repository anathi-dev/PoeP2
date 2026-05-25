/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.chatapp.c1;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {
    private Login login;

    @BeforeEach
    void setUp() {
        login = new Login();
    }

    @Test
    void testUsernameValid_ReturnsWelcomeMessage() {
        login.registerUser("Kyle", "Smith", "kyl_1", "Ch&sec@ke99l", "+27838968976");
        String msg = login.returnLoginStatus("kyl_1", "Ch&sec@ke99l");
        assertEquals("Welcome Kyle Smith, it is great to see you again.", msg);
    }

    @Test
    void testUsernameInvalid_ReturnsErrorMessage() {
        String result = login.registerUser("Kyle", "Smith", "kyle!!!!!!", "Ch&sec@ke99l", "+27838968976");
        assertEquals("Username is not correctly formatted; please ensure that your username contains an underscore and is no more than five characters in length.", result);
    }

    @Test
    void testPasswordValid_ReturnsSuccessMessage() {
        assertEquals("Password successfully captured.", login.getPasswordSuccessMessage());
    }

    @Test
    void testPasswordInvalid_ReturnsErrorMessage() {
        String result = login.registerUser("Kyle", "Smith", "kyl_1", "password", "+27838968976");
        assertEquals("Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.", result);
    }

    @Test
    void testCellPhoneValid_ReturnsSuccessMessage() {
        assertEquals("Cell number successfully captured.", login.getCellPhoneSuccessMessage());
    }

    @Test
    void testCellPhoneInvalid_ReturnsErrorMessage() {
        String result = login.registerUser("Kyle", "Smith", "kyl_1", "Ch&sec@ke99l", "08966553");
        assertEquals("Cell phone number incorrectly formatted or does not contain international code.", result);
    }

    @Test
    void testLoginUser_True() {
        login.registerUser("Jane", "Doe", "ja_ne", "Test@123", "+27721234567");
        assertTrue(login.loginUser("ja_ne", "Test@123"));
    }

    @Test
    void testLoginUser_False() {
        login.registerUser("Jane", "Doe", "ja_ne", "Test@123", "+27721234567");
        assertFalse(login.loginUser("ja_ne", "wrong"));
    }

    @Test
    void testCheckUserName_True() {
        assertTrue(login.checkUserName("kyl_1"));
    }

    @Test
    void testCheckUserName_False() {
        assertFalse(login.checkUserName("kyle!!!!!!"));
    }

    @Test
    void testCheckPasswordComplexity_True() {
        assertTrue(login.checkPasswordComplexity("Ch&sec@ke99l"));
    }

    @Test
    void testCheckPasswordComplexity_False() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    @Test
    void testCheckCellPhoneNumber_True() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    void testCheckCellPhoneNumber_False() {
        assertFalse(login.checkCellPhoneNumber("08966553"));
    }
}


    


    

