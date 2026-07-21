USE cognizant_training;

DELIMITER $$

CREATE PROCEDURE DisplayEmployeesUsingCursor()

BEGIN

    DECLARE finished INT DEFAULT 0;

    DECLARE empId INT;
    DECLARE empName VARCHAR(100);
    DECLARE empDepartment VARCHAR(50);
    DECLARE empSalary DECIMAL(10,2);

    DECLARE employeeCursor CURSOR FOR

        SELECT EmployeeID,
               Name,
               Department,
               Salary
        FROM Employees;

    DECLARE CONTINUE HANDLER FOR NOT FOUND
        SET finished = 1;

    OPEN employeeCursor;

    employee_loop: LOOP

        FETCH employeeCursor
        INTO empId,
             empName,
             empDepartment,
             empSalary;

        IF finished = 1 THEN
            LEAVE employee_loop;
        END IF;

        SELECT
            empId AS EmployeeID,
            empName AS EmployeeName,
            empDepartment AS Department,
            empSalary AS Salary;

    END LOOP;

    CLOSE employeeCursor;

END $$

DELIMITER ;