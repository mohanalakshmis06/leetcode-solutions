# Write your MySQL query statement below
Select p.product_id, round(sum(u.units*p.price)/sum(u.units),2) as average_price
from UnitsSold u join Prices p
on u.product_id=p.product_id 
where u.purchase_date>=p.start_date and u.purchase_date<=p.end_date
group by p.product_id

union

SELECT product_id, 0 AS average_price
FROM Prices
WHERE product_id NOT IN (SELECT product_id FROM UnitsSold);

