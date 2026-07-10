# Write your MySQL query statement below
Select id, 
Case 
When p_id is null then "Root"
When id in(Select distinct p_id from Tree where p_id is not null) then "Inner"
else
"Leaf"
End as Type from Tree;


