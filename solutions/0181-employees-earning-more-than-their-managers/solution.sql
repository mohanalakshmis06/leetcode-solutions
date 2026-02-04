# Write your MySQL query statement below
Select e1.name as Employee from Employee e1 join Employee e2 on e1.salary>e2.salary and e2.id=e1.managerId;
