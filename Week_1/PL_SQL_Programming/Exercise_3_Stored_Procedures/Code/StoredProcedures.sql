USE cognizant_training;

DELIMITER $$

-- Procedure 1 : Display all employees

CREATE PROCEDURE DisplayEmployees()
BEGIN

    SELECT * FROM Employees;

END $$


-- Procedure 2 : Search employee by ID

CREATE PROCEDURE GetEmployee(IN empId INT)
BEGIN

    SELECT *
    FROM Employees
    WHERE EmployeeID = empId;

END $$


-- Procedure 3 : Increase Salary

CREATE PROCEDURE IncreaseSalary
(
    IN empId INT,
    IN incrementAmount DECIMAL(10,2)
)
BEGIN

    UPDATE Employees

    SET Salary = Salary + incrementAmount

    WHERE EmployeeID = empId;

    SELECT *
    FROM Employees
    WHERE EmployeeID = empId;

END $$

DELIMITER ;