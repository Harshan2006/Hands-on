package com.cognizant.tdd.exercise6;

public class EmployeeService {

    private EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public String getEmployee(int id) {
        return repository.findEmployeeById(id);
    }
}