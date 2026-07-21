package com.cognizant.tdd.exercise2;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class UserServiceTest {

    private UserService userService;

    @BeforeAll
    static void beforeAllTests() {
        System.out.println("===== Starting JUnit Tests =====");
    }

    @AfterAll
    static void afterAllTests() {
        System.out.println("===== All Tests Completed =====");
    }

    @BeforeEach
    void setUp() {
        userService = new UserService();
        System.out.println("Creating UserService object...");
    }

    @AfterEach
    void tearDown() {
        System.out.println("Test Finished.");
    }

    @Test
    void testValidUser() {
        assertTrue(userService.isValidUser("Harshan"));
    }

    @Test
    void testInvalidUser() {
        assertFalse(userService.isValidUser(""));
    }

    @Test
    void testApplicationName() {
        assertNotNull(userService.getApplicationName());
    }
}