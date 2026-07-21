package com.cognizant.tdd.exercise4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class PaymentServiceTest {

    @Mock
    private PaymentGateway paymentGateway;

    @InjectMocks
    private PaymentService paymentService;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testPayment() {

        when(paymentGateway.processPayment(5000))
                .thenReturn("Mock Payment Successful");

        String result = paymentService.makePayment(5000);

        assertEquals("Mock Payment Successful", result);

        verify(paymentGateway).processPayment(5000);
    }
}