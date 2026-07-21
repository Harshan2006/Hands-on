USE cognizant_training;

DELIMITER $$

-- =====================================
-- Employee Details Procedure
-- =====================================

CREATE PROCEDURE Package_DisplayEmployees()
BEGIN

    SELECT *
    FROM Employees;

END $$

-- =====================================
-- Employee Count Function
-- =====================================

CREATE FUNCTION Package_TotalEmployees()

RETURNS INT

DETERMINISTIC

BEGIN

    DECLARE total INT;

    SELECT COUNT(*)

    INTO total

    FROM Employees;

    RETURN total;

END $$

-- =====================================
-- Employee Search Procedure
-- =====================================

CREATE PROCEDURE Package_SearchEmployee
(
    IN empId INT
)

BEGIN

    SELECT *

    FROM Employees

    WHERE EmployeeID = empId;

END $$

DELIMITER ;