USE cognizant_training;

DELIMITER $$

CREATE PROCEDURE FindEmployee(IN empId INT)
BEGIN

    DECLARE empName VARCHAR(100);

    DECLARE CONTINUE HANDLER FOR NOT FOUND
    BEGIN
        SELECT 'Employee Not Found' AS Message;
    END;

    SELECT Name
    INTO empName
    FROM Employees
    WHERE EmployeeID = empId;

    IF empName IS NOT NULL THEN

        SELECT empId AS EmployeeID,
               empName AS EmployeeName;

    END IF;

END $$

DELIMITER ;