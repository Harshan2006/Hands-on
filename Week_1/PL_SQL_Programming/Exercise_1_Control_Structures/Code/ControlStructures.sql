USE cognizant_training;

DELIMITER $$

CREATE PROCEDURE EmployeeBonus(IN empSalary DECIMAL(10,2))
BEGIN

    DECLARE bonus DECIMAL(10,2);

    -- IF ELSE

    IF empSalary >= 60000 THEN
        SET bonus = empSalary * 0.20;
    ELSE
        SET bonus = empSalary * 0.10;
    END IF;

    SELECT
        empSalary AS Salary,
        bonus AS Bonus;

END $$

DELIMITER ;