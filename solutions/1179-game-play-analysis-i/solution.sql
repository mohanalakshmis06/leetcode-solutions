# Write your MySQL query statement below
Select player_id,event_date as first_login from Activity a where event_date=(Select min(event_date) from Activity b where a.player_id=b.player_id);
