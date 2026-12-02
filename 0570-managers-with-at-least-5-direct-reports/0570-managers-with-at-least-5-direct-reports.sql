# Write your MySQL query statement be
select name from Employee 
where id in (
    select managerId
    from Employee
    group by managerId
    having count(managerId) >=5
);