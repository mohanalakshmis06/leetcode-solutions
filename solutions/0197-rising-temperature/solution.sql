# Write your MySQL query statement below
Select w1.id as id from Weather w1 join Weather w2 on w1.temperature>w2.temperature and DateDiff(w1.recordDate,w2.recordDate)=1;
