package com.cognizant.tdd.exercise3;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class UserManagerTest {

    @Test
    void testRegisterUser() {

        NotificationService mockService = mock(NotificationService.class);

        when(mockService.sendNotification("Harshan"))
                .thenReturn("Mock Notification");

        UserManager manager = new UserManager(mockService);

        String result = manager.registerUser("Harshan");

        assertEquals("Mock Notification", result);

        verify(mockService).sendNotification("Harshan");
    }
}