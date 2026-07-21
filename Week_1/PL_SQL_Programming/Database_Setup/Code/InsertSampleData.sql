USE cognizant_training;



INSERT INTO Customers VALUES
(1,'John Doe','1985-05-15',1000,NOW()),
(2,'Jane Smith','1990-07-20',1500,NOW()),
(3,'Robert Brown','1988-11-10',2500,NOW());



INSERT INTO Accounts VALUES
(101,1,'Savings',1000,NOW()),
(102,2,'Checking',1500,NOW()),
(103,3,'Savings',2500,NOW());



INSERT INTO Transactions VALUES
(1,101,NOW(),200,'Deposit'),
(2,102,NOW(),300,'Withdrawal'),
(3,103,NOW(),500,'Deposit');



INSERT INTO Loans VALUES
(201,1,50000,7.5,'2025-01-01','2030-01-01'),
(202,2,80000,8.2,'2024-06-01','2032-06-01');



INSERT INTO Employees VALUES
(101,'Harshan','Developer',55000,'IT','2024-01-10'),
(102,'Rahul','Manager',70000,'HR','2023-02-15'),
(103,'Kiran','Analyst',60000,'Finance','2022-07-12');