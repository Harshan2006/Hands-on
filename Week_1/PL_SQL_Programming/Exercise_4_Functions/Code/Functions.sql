USE cognizant_training;

DELIMITER $$

-- Function 1 : Calculate Annual Salary

CREATE FUNCTION CalculateAnnualSalary
(
    monthlySalary DECIMAL(10,2)
)

RETURNS DECIMAL(10,2)

DETERMINISTIC

BEGIN

    RETURN monthlySalary * 12;

END $$


-- Function 2 : Calculate Bonus

CREATE FUNCTION CalculateBonus
(
    salary DECIMAL(10,2)
)

RETURNS DECIMAL(10,2)

DETERMINISTIC

BEGIN

    IF salary >= 60000 THEN

        RETURN salary * 0.20;

    ELSE

        RETURN salary * 0.10;

    END IF;

END $$


-- Function 3 : Employee Count by Department

CREATE FUNCTION EmployeeCount
(
    dept VARCHAR(50)
)

RETURNS INT

DETERMINISTIC

BEGIN

    DECLARE totalEmployees INT;

    SELECT COUNT(*)
    INTO totalEmployees

    FROM Employees

    WHERE Department = dept;

    RETURN totalEmployees;

END $$

DELIMITER ;