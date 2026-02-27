// 1. Distinct
select distinct country from user


// 2. Count Distinct
SELECT COUNT(DISTINCT Country) FROM Customers;


// 3. Where clause can be clubed with (=, >, <, >=, <=, !=, BETWEEN, LIKE, IN
SELECT * FROM Customers WHERE CustomerID=1;
SELECT * FROM Customers WHERE CustomerID > 80;


// 4. Order By -> used to sort result set into ascending or descending order
SELECT * FROM Products ORDER BY Price DESC;
SELECT * FROM Customers ORDER BY Country, CustomerName; // both Country and CustomerName will be sorted in ascending
SELECT * FROM Customers ORDER BY Country asc, CustomerName desc; // Country in ascending order and CustomerName in 
																// descending order
// 5. AND operator
SELECT * FROM Customers WHERE Country = 'Brazil' AND City = 'Rio de Janeiro' AND CustomerID > 50;

// 6. OR operator
SELECT * FROM Customers WHERE Country = 'Germany' OR Country = 'Spain';
SELECT * FROM Customers WHERE City = 'Berlin' OR CustomerName LIKE 'G%' OR Country = 'Norway';

// 7. NOT operator
SELECT * FROM Customers WHERE NOT Country = 'Spain';

// 8. NOT LIKE
SELECT * FROM Customers WHERE CustomerName NOT LIKE 'A%';

// 9. NOT BETWEEN
SELECT * FROM Customers WHERE CustomerID NOT BETWEEN 10 AND 60;

//10 NOT IN
SELECT * FROM Customers WHERE City NOT IN ('Paris', 'London');

// 11 NOT Greater than
SELECT * FROM Customers WHERE NOT CustomerID > 50;

// 12 NOT Less Than
SELECT * FROM Customers WHERE NOT CustomerId < 50;