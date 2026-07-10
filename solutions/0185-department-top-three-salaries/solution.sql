# Write your MySQL query statement below
# Write your MySQL query statement below
with t1 as
(
    Select d.name as Department, e.name as Employee,e.salary as Salary, dense_rank() over (partition by e.departmentId order by e.salary desc) as mk from Department d join Employee e on d.id=e.departmentId
)
Select Department,Employee,Salary from t1 where mk<4; 
