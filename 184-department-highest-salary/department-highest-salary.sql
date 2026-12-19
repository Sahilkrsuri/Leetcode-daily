/* Write your PL/SQL query statement below */
Select department, employee, salary
from(
    select d.name department,
            e.name employee,
            e.salary salary,
            dense_rank() over (
                partition by e.departmentid
                order by e.salary desc
            ) rid
    from employee e inner join department d
    ON e.departmentid = d.id 
)
where rid=1;