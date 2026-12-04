# Write your MySQL query statement below
SELECT
    ROUND(
        COUNT(DISTINCT a.player_id) / COUNT(DISTINCT p.player_id),
        2
    ) AS fraction
FROM (
    SELECT
        player_id,
        MIN(event_date) AS first_login
    FROM Activity
    GROUP BY player_id
) AS p
LEFT JOIN Activity AS a
    ON p.player_id = a.player_id
    AND a.event_date = DATE_ADD(p.first_login, INTERVAL 1 DAY);