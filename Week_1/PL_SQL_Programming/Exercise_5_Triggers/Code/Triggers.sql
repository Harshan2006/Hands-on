USE cognizant_training;

-- Create Audit Table

CREATE TABLE EmployeeAudit (

    AuditID INT AUTO_INCREMENT PRIMARY KEY,

    EmployeeID INT,

    OldSalary DECIMAL(10,2),

    NewSalary DECIMAL(10,2),

    UpdatedOn DATETIME

);

DELIMITER $$

CREATE TRIGGER SalaryAuditTrigger

AFTER UPDATE

ON Employees

FOR EACH ROW

BEGIN

    IF OLD.Salary <> NEW.Salary THEN

        INSERT INTO EmployeeAudit
        (
            EmployeeID,
            OldSalary,
            NewSalary,
            UpdatedOn
        )

        VALUES
        (
            OLD.EmployeeID,
            OLD.Salary,
            NEW.Salary,
            NOW()
        );

    END IF;

END $$

DELIMITER ;