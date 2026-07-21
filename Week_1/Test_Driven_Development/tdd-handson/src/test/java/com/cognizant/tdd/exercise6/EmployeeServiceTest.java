package com.cognizant.tdd.exercise6;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class EmployeeServiceTest {

    @Test
    void testGetEmployee() {

        EmployeeRepository repository = mock(EmployeeRepository.class);

        when(repository.findEmployeeById(101))
                .thenReturn("Harshan");

        EmployeeService service = new EmployeeService(repository);

        String result = service.getEmployee(101);

        assertEquals("Harshan", result);

        verify(repository).findEmployeeById(101);
    }
}