# Write your MySQL query statement below
Select request_at as Day, round(sum(Case when status!="completed" then 1 else 0 end)/count(*),2) as 'Cancellation Rate'
from Trips
where client_id not in (Select users_id from Users where banned="Yes")
and driver_id not in (Select users_id from Users where banned="Yes")
and request_at>="2013-10-01" and request_at<="2013-10-03" group by request_at;
