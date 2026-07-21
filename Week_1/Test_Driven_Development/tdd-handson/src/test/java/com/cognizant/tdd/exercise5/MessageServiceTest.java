package com.cognizant.tdd.exercise5;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class MessageServiceTest {

    private MessageService service = new MessageService();

    @Test
    void testMessage() {
        assertEquals("Welcome to Spring Testing", service.getMessage());
    }
}