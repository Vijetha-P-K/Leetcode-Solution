# Write your MySQL query statement below
SELECT DISTINCT num AS ConsecutiveNums
FROM (
    SELECT
        num,
        id,
        LAG(num) OVER (ORDER BY id) AS prev_num,
        LEAD(num) OVER (ORDER BY id) AS next_num,
        LAG(id) OVER (ORDER BY id) AS prev_id,
        LEAD(id) OVER (ORDER BY id) AS next_id
    FROM Logs
) AS t
WHERE num = prev_num
  AND num = next_num
  AND id = prev_id + 1
  AND next_id = id + 1;