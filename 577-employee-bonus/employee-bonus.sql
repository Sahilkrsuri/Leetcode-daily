# Write your MySQL query statement below
select name , bonus
from Employee e left join Bonus b
ON e.empid = b.empid
where bonus < 1000 or bonus is null;